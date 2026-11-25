package pelajaran.ketiga.Model;

public class    Jurusan {
    private int id;
    private String kode_jurusan;
    private String nama_jurusan;
    private String jejang;

    public Jurusan(int id, String kode_jurusan, String nama_jurusan, String jejang) {
        setId(id);
        setKodeJurusan(kode_jurusan);
        setNamaJurusan(nama_jurusan);
        setJejang(jejang);
    }

    public int getId() {
        return id;
    }

    public String getKodeJurusan() {
        return kode_jurusan;
    }

    public String getNamaJurusan() {
        return nama_jurusan;
    }

    public String getJejang() {
        return jejang;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id Tidak Boleh Negatif!");
        }
        this.id = id;
    }

    public void setKodeJurusan(String kode_jurusan) {
        if (kode_jurusan == null || kode_jurusan.isBlank()) {
            throw new IllegalArgumentException("Kode Jurusan Tidak Boleh Kosong!");
        }

        this.kode_jurusan = kode_jurusan.trim().toUpperCase();
    }

    public void setNamaJurusan(String nama_jurusan) {
        if (nama_jurusan == null || nama_jurusan.isBlank()) {
            throw new IllegalArgumentException("Nama Jurusan Tidak Boleh Kosong!");
        }

        this.nama_jurusan = nama_jurusan.trim();
    }

    public void setJejang(String jejang) {
        if (jejang == null || jejang.isBlank()) {
            throw new IllegalArgumentException("Jejang Tidak Boleh Kosong!");
        }

        this.jejang = jejang.trim();
    }
}
