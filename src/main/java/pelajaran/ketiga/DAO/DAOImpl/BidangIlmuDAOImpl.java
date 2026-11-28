package pelajaran.ketiga.DAO.DAOImpl;

import pelajaran.ketiga.DAO.BidangIlmuDAO;
import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.BidangIlmu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BidangIlmuDAOImpl implements BidangIlmuDAO {
    public void insert(BidangIlmu b) throws SQLException {
        String sql = "INSERT INTO bidang_ilmu (nama_bidang) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNamaBidang());
            ps.executeUpdate();
        }
    }

    public List<BidangIlmu> findAll() throws SQLException {
        String sql = "SELECT id_bidang, nama_bidang FROM bidang_ilmu ORDER BY id_bidang";
        List<BidangIlmu> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatBidangIlmu(rs));
            }
        }

        return isiData;
    }

    public BidangIlmu findById(int id_bidang) throws SQLException {
        String sql = "SELECT id_bidang, nama_bidang FROM bidang_ilmu WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_bidang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatBidangIlmu(rs);
                }
            }
        }
        return null;
    }

    public void update(BidangIlmu b) throws SQLException {
        String sql = "UPDATE bidang_ilmu SET nama_bidang = ? WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNamaBidang());
            ps.setInt(2, b.getIdBidang());
            ps.executeUpdate();
        }
    }

    public void delete(int id_bidang) throws SQLException {
        String sql = "DELETE FROM bidang_ilmu WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, id_bidang);
                    ps.executeUpdate();
        }
    }

    private BidangIlmu buatBidangIlmu(ResultSet rs) throws SQLException {
        return new BidangIlmu(
                rs.getInt("id_bidang"),
                rs.getString("nama_bidang"));
    }
}
