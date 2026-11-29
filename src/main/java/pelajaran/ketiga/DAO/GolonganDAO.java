package pelajaran.ketiga.DAO;

import pelajaran.ketiga.Model.Golongan;
import java.sql.*;
import java.util.List;

public interface GolonganDAO {
    void insert(Golongan g) throws SQLException;

    List<Golongan> findAll() throws SQLException;

    Golongan findById(int id_golongan) throws SQLException;

    void update(Golongan g) throws SQLException;

    void delete(int id_golongan) throws SQLException;
}
