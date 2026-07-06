package soal3;

public class Prodi {
    private String kodeProdi;   // contoh: "SI"
    private String namaProdi;   // contoh: "Sistem Informasi"
    private String namaKaprodi;

    public Prodi(String kodeProdi, String namaProdi, String namaKaprodi) {
        this.kodeProdi   = kodeProdi;
        this.namaProdi   = namaProdi;
        this.namaKaprodi = namaKaprodi;
    }

    public String getKodeProdi()   { return kodeProdi; }
    public String getNamaProdi()   { return namaProdi; }
    public String getNamaKaprodi() { return namaKaprodi; }

    public void setNamaKaprodi(String namaKaprodi) { this.namaKaprodi = namaKaprodi; }

    @Override
    public String toString() {
        return "Prodi[" + kodeProdi + " - " + namaProdi + "]";
    }
}
