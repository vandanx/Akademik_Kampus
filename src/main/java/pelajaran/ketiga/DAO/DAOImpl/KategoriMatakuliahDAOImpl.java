package pelajaran.ketiga.DAO.DAOImpl;

import pelajaran.ketiga.DAO.KategoriMatakuliahDAO;
import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.KategoriMatakuliah;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

public class KategoriMatakuliahDAOImpl implements KategoriMatakuliahDAO {

    public void insert(KategoriMatakuliah km) throws SQLException {
        String sql = "INSERT INTO kategori_matakuliah (nama_kategori) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, km.getNamaKategori());
            ps.executeUpdate();
        }
    }

    public List<KategoriMatakuliah> findAll() throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_matakuliah ORDER BY id_kategori";
        List<KategoriMatakuliah> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatKategoriMatakuliah(rs));
            }
        }
        return isiData;
    }

    public KategoriMatakuliah findById(int id_kategori) throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_matakuliah WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kategori);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatKategoriMatakuliah(rs);
                }
            }
        }
        return null;
    }

    public void update(KategoriMatakuliah km) throws SQLException {
        String sql = "UPDATE kategori_matakuliah SET nama_kategori = ? WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, km.getNamaKategori());
            ps.setInt(2, km.getIdKategori());
            ps.executeUpdate();
        }
    }

    public void delete(int id_kategori) throws SQLException {
        String sql = "DELETE FROM kategori_matakuliah WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kategori);
            ps.executeUpdate();
        }
    }

    private KategoriMatakuliah buatKategoriMatakuliah(ResultSet rs) throws SQLException {
        return new KategoriMatakuliah(
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"));
    }
}
