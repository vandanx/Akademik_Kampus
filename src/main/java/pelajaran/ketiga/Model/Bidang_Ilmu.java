package pelajaran.ketiga.Model;

public class Bidang_Ilmu {
    private int id_bidang;
    private String nama_bidang;

    public Bidang_Ilmu(int id_bidang, String nama_bidang) {
        setIdBidang(id_bidang);
        setNamaBidang(nama_bidang);
    }

    public int getIdBidang() {
        return id_bidang;
    }

    public String getNamaBidang() {
        return nama_bidang;
    }

    public void setIdBidang(int id_bidang) {
        if (id_bidang < 0) {
            throw new IllegalArgumentException("Id Bidang Tidak Boleh Negatif!");
        }

        this.id_bidang = id_bidang;
    }

    public void setNamaBidang(String nama_bidang) {
        if (nama_bidang == null || nama_bidang.isBlank()) {
            throw new IllegalArgumentException("Nama Bidang Tidak Boleh Kosong!");
        }

        this.nama_bidang = nama_bidang.trim();
    }
}
