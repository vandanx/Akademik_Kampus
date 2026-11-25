package pelajaran.ketiga.Model;

public class Kategori_Matakuliah {
    private int id_kategori;
    private String nama_kategori;

    public Kategori_Matakuliah(int id_kategori, String nama_kategori) {
        setIdKategori(id_kategori);
        setNamaKategori(nama_kategori);
    }

    public int getIdKategori() {
        return id_kategori;
    }

    public String getNamaKategori() {
        return nama_kategori;
    }

    public void setIdKategori(int id_kategori) {
        if (id_kategori < 0) {
            throw new IllegalArgumentException("Id Kategori Tidak Boleh Negatif!");
        }

        this.id_kategori = id_kategori;
    }

    public void setNamaKategori(String nama_kategori) {
        if (nama_kategori == null || nama_kategori.isBlank()) {
            throw new IllegalArgumentException("Nama Kategori Tidak Boleh Kosong!");
        }

        this.nama_kategori = nama_kategori.trim();
    }
}
