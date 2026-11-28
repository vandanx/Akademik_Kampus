package pelajaran.ketiga.DAO;

import java.sql.*;
import java.util.List;
import pelajaran.ketiga.Model.Kecamatan;

public interface KecamatanDAO {
    void insert(Kecamatan kc) throws SQLException;

    List<Kecamatan> findAll() throws SQLException;

    Kecamatan findById(int id_kecamatan) throws SQLException;

    void update(Kecamatan kc) throws SQLException;

    void delete(int id_kecamatan) throws SQLException;
}
