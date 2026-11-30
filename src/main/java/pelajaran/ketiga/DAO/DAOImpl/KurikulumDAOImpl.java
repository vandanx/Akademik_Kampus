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
    public void insert(Kurikulum km) throws SQLException {

    }

    public List<Kurikulum> findAll() throws SQLException {
        List<Kurikulum> isiData = new ArrayList<>();

        return isiData;
    }

    public Kurikulum findById(int id_kurikulum) throws SQLException {
        return null;
    }

    public void update(Kurikulum kr) throws SQLException {

    }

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
