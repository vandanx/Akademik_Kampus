package pelajaran.ketiga.DAO;

import pelajaran.ketiga.Model.Beasiswa;
import java.util.List;
import java.sql.*;

public interface BeasiswaDAO {
    void insert(Beasiswa bs) throws SQLException;

    List<Beasiswa> findAll() throws SQLException;

    Beasiswa findById(int id_kategori) throws SQLException;

    void update(Beasiswa bs) throws SQLException;

    void delete(int id_kategori) throws SQLException;
}
