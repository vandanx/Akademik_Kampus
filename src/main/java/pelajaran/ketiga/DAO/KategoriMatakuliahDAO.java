package pelajaran.ketiga.DAO;

import pelajaran.ketiga.Model.KategoriMatakuliah;
import java.sql.*;
import java.util.List;

public interface KategoriMatakuliahDAO {
    void insert(KategoriMatakuliah km) throws SQLException;

    List<KategoriMatakuliah> findAll() throws SQLException;

    KategoriMatakuliah findById(int id_kategori) throws SQLException;

    void update(KategoriMatakuliah km) throws SQLException;

    void delete(int id_kategori) throws SQLException;
}
