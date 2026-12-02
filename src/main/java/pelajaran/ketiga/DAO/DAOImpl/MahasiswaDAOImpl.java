package pelajaran.ketiga.DAO.DAOImpl;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import pelajaran.ketiga.DAO.MahasiswaDAO;
import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.Kecamatan;
import pelajaran.ketiga.Model.Jurusan;
import pelajaran.ketiga.Model.AsalSekolah;

public class MahasiswaDAOImpl implements MahasiswaDAO {
    private static final String SELECT_JOIN = "SELECT m.nim, m.nama_mahasiswa, m.jenis_kelamin, m.tempat_lahir, m.tanggal_lahir, m.alamat, m.tahun_masuk, m.status_mahasiswa, m.no_hp, m.email, k.id_kecamatan AS mhs_id_kecamatan, k.nama_kecamatan AS mhs_nama_kecamatan, k.kabupaten_kota AS mhs_kabupaten_kota, k.provinsi AS mhs_provinsi, j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi FROM mahasiswa m JOIN kecamatan k ON m.id_kecamatan = k.id_kecamatan JOIN jurusan j ON m.id_jurusan = j.id_jurusan JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan";
}
