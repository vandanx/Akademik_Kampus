package pelajaran.ketiga.DAO;

import java.sql.*;
import pelajaran.ketiga.Model.BidangIlmu;
import java.util.List;

public interface BidangIlmuDAO {
    void insert(BidangIlmu b) throws SQLException;

    List<BidangIlmu> findAll() throws SQLException;

    BidangIlmu findById(int id_bidang) throws SQLException;

    void update(BidangIlmu b) throws SQLException;

    void delete(int id_bidang) throws SQLException;
}
