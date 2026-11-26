package pelajaran.ketiga.Model;

public class Krs {
    private int id_krs;
    private Mahasiswa mahasiswa;
    private Pengampu_Matakuliah pengampu_matakuliah;

    public Krs(int id_krs, Mahasiswa mahasiswa, Pengampu_Matakuliah pengampu_matakuliah) {

    }

    public int getIdKrs() {
        return id_krs;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public Pengampu_Matakuliah getPengampuMatakuliah() {
        return pengampu_matakuliah;
    }

    public void setIdKrs(int id_krs) {
        if (id_krs < 0) {
            throw new IllegalArgumentException("Id Krs Tidak Boleh Negatif!");
        }

        this.id_krs = id_krs;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        if (mahasiswa == null) {
            throw new IllegalArgumentException("Mahasiswa Tidak Boleh Kosong!");
        }

        this.mahasiswa = mahasiswa;
    }

    public void setPengampuMatakuliah(Pengampu_Matakuliah pengampu_matakuliah) {
        if (pengampu_matakuliah == null) {
            throw new IllegalArgumentException("Pengampu Matakuliah Tidak Boleh Kosong!");
        }

        this.pengampu_matakuliah = pengampu_matakuliah;
    }
}
