package pelajaran.ketiga.DAO;

import pelajaran.ketiga.Model.Dosen;
import java.sql.*;
import java.util.List;

public interface DosenDAO {
    void insert(Dosen ds) throws SQLException;

    List<Dosen> findAll() throws SQLException;

    Dosen findByNidn(String nidn) throws SQLException;

    void update(Dosen ds) throws SQLException;

    void delete(String nidn) throws SQLException;
}
