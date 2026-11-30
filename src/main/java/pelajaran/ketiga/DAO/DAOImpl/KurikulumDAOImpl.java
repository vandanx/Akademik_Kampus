package pelajaran.ketiga.DAO.DAOImpl;

import pelajaran.ketiga.DAO.KurikulumDAO;
import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.Kurikulum;
import pelajaran.ketiga.Model.Jurusan;
import java.time.Year;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KurikulumDAOImpl implements KurikulumDAO {
    private static final String SELECT_JOIN = "SELECT k.id_kurikulum, k.tahun_kurikulum, k.nama_kurikulum, j.id_jurusan, j.kode_jurusan, j.nama_jurusan, j.jenjang FROM kurikulum k JOIN jurusan j ON k.id_jurusan = j.id_jurusan";

    @Override 
    public void insert(Kurikulum km) throws SQLException {

    }

    @Override 
    public List<Kurikulum> findAll() throws SQLException {
        List<Kurikulum> isiData = new ArrayList<>();

        return isiData;
    }

    @Override 
    public Kurikulum findById(int id_kurikulum) throws SQLException {
        return null;
    }

    @Override 
    public void update(Kurikulum kr) throws SQLException {

    }

    @Override 
    public void delete(int id_kurikulum) throws SQLException {

    }

    public Kurikulum buatKurikulum(ResultSet rs) throws SQLException {
        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        return new Kurikulum(
                rs.getInt("id_kurikulum"),
                Year.of(rs.getInt("tahun_kurikulum")),
                rs.getString("nama_kurikulum"),
                jurusan);
    }
}
