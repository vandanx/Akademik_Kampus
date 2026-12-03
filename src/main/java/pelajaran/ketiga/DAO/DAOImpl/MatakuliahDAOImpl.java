package pelajaran.ketiga.DAO.DAOImpl;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.time.Year;

import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.Matakuliah;
import pelajaran.ketiga.Model.KategoriMatakuliah;
import pelajaran.ketiga.Model.Kurikulum;
import pelajaran.ketiga.Model.Jurusan;
import pelajaran.ketiga.DAO.MatakuliahDAO;

public class MatakuliahDAOImpl implements MatakuliahDAO {
    private static final String SELECT_JOIN = "SELECT mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, km.id_kategori, km.nama_kategori, kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, j.id_jurusan, j.kode_jurusan, j.nama_jurusan, j.jenjang FROM matakuliah mk JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum JOIN jurusan j ON kr.id_jurusan = j.id_jurusan";

    @Override
    public void inser(Matakuliah mk) throws SQLException {

    }

    @Override
    public List<Matakuliah> findAll() throws SQLException {
        List<Matakuliah> isiData = new ArrayList<>();

        return isiData;
    }

    @Override
    public Matakuliah findByKodeMk(String kode_mk) throws SQLException {
        return null;
    }

    @Override
    public void update(Matakuliah mk) throws SQLException {

    }

    @Override
    public void delete(String kode_mk) throws SQLException {

    }

    public Matakuliah buatMatakuliah(ResultSet rs) throws SQLException {
        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        KategoriMatakuliah kategoriMatakuliah = new KategoriMatakuliah(
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"));

        Kurikulum kurikulum = new Kurikulum(
                rs.getInt("id_kurikulum"),
                Year.of(rs.getInt("tahun_kurikulum")),
                rs.getString("nama_kurikulum"),
                jurusan);

        return new Matakuliah(
                rs.getString("kode_mk"),
                rs.getString("nama_mk"),
                rs.getInt("sks"),
                rs.getInt("semester"),
                kategoriMatakuliah,
                kurikulum);
    }
}
