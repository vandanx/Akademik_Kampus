package pelajaran.ketiga.DAO.DAOImpl;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.time.Year;

import pelajaran.ketiga.DAO.KrsDAO;
import pelajaran.ketiga.Database.DatabaseConnection;
import pelajaran.ketiga.Model.Krs;
import pelajaran.ketiga.Model.Mahasiswa;
import pelajaran.ketiga.Model.Kecamatan;
import pelajaran.ketiga.Model.Jurusan;
import pelajaran.ketiga.Model.AsalSekolah;
import pelajaran.ketiga.Model.Dosen;
import pelajaran.ketiga.Model.BidangIlmu;
import pelajaran.ketiga.Model.PangkatAkademik;
import pelajaran.ketiga.Model.Golongan;

public class KrsDAOImpl implements KrsDAO {

    private static final String SELECT_JOIN = "SELECT k.id_krs, m.nim, m.nama_mahasiswa, m.jenis_kelamin, m.tempat_lahir, m.tanggal_lahir, m.alamat, m.tahun_masuk, m.status_mahasiswa, m.no_hp, m.email, kec.id_kecamatan AS mhs_id_kecamatan, kec.nama_kecamatan AS mhs_nama_kecamatan, kec.kabupaten_kota AS mhs_kabupaten_kota, kec.provinsi AS mhs_provinsi, j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi, pm.tahun_akademik, pm.semester_akademik, d.nidn, d.nama_dosen, d.jenis_kelamin, d.tempat_lahir, d.alamat, d.no_hp, d.email, jrs.id_jurusan AS djrs_id_jurusan, jrs.kode_jurusan AS djrs_kode_jurusan, jrs.nama_jurusan AS djrs_jenjang, bi.id_bidang, p.id_pangkat, p.nama_pangkat, g.id_golongan, g.kode_golongan, g.keterangan, mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, km.id_kategori, km.nama_kategori, kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, jk.id_jurusan AS kjrs_id_jurusan, jk.kode_jurusan AS kjrs_kode_jurusan, jk.nama_jurusan AS kjrs_nama_jurusan, jk.jenjang AS kjrs_jenjang FROM krs k JOIN mahasiswa m ON k.nim = m.nim JOIN kecamatan kec ON m.id_kecamatan = kec.id_kecamatan JOIN jurusan j ON m.id_jurusan = j.id_jurusan JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan JOIN pengampu_matakuliah pm ON k.id_pengampu = pm.id_pengampu JOIN dosen d ON pm.nidn = d.nidn JOIN jurusan jrs ON d.id_jurusan = kjrs.id_jurusan JOIN bidang_ilmu bi ON d.id_bidang = bi.id_bidang JOIN pangkat_akademik p ON d.id_pangkat = p.id_pangkat JOIN golongan g ON d.id_golongan = g.id_golongan JOIN matakuliah mk ON pm.kode_mk = mk.kode_mk JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum JOIN jurusan jk ON kr.id_jurusan = jk.id_jurusan";

    @Override
    public void insert(Krs k) throws SQLException {

    }

    @Override
    public List<Krs> findAll() throws SQLException {
        List<Krs> isiData = new ArrayList<>();

        return isiData;
    }

    @Override
    public Krs findById(int id_krs) throws SQLException {
        return null;
    }

    @Override
    public void update(Krs k) throws SQLException {

    }

    @Override
    public void delete(int id_krs) throws SQLException {

    }

    private Kecamatan buatKecamatan(ResultSet rs, String alias) throws SQLException {
        return new Kecamatan(
                rs.getInt("id_kecamatan"),
                rs.getString("nama_kecamatan"),
                rs.getString("kabupaten_kota"),
                rs.getString("provinsi"));
    }

    private Jurusan buatJurusan(ResultSet rs, String alias) throws SQLException {
        return new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));
    }

    private Krs buatKrs(ResultSet rs) throws SQLException {
        Kecamatan kecamatanMahasiswa = buatKecamatan(rs, "mhs_");
        Kecamatan kecamatanAsalSekolah = buatKecamatan(rs, "sek_");

        Jurusan jurusanMahasiswa = buatJurusan(rs, "j");
        Jurusan jurusanDosen = buatJurusan(rs, "djrs_");
        Jurusan jurusanKurikulum = buatJurusan(rs, "kjrs_");

        AsalSekolah asalSekolah = new AsalSekolah(
                rs.getInt("id_sekolah"),
                rs.getString("npsn"),
                rs.getString("nama_sekolah"),
                rs.getString("jenis_sekolah"),
                kecamatanAsalSekolah);

        Mahasiswa mahasiswa = new Mahasiswa(
                SELECT_JOIN,
                SELECT_JOIN,
                0,
                SELECT_JOIN,
                null,
                SELECT_JOIN,
                kecamatanMahasiswa,
                jurusanMahasiswa,
                asalSekolah,
                null,
                SELECT_JOIN,
                SELECT_JOIN,
                SELECT_JOIN);
    }
}
