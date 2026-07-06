package soal3;

public class Mahasiswa {
    // Konstanta status aktif
    public static final String AKTIF  = "Aktif";
    public static final String CUTI   = "Cuti";
    public static final String LULUS  = "Lulus";

    private String nim;
    private String namaLengkap;
    private int    angkatan;      // tahun masuk
    private String statusAktif;

    public Mahasiswa(String nim, String namaLengkap, int angkatan, String statusAktif) {
        this.nim          = nim;
        this.namaLengkap  = namaLengkap;
        this.angkatan     = angkatan;
        this.statusAktif  = statusAktif;
    }

    public String getNim()          { return nim; }
    public String getNamaLengkap()  { return namaLengkap; }
    public int    getAngkatan()     { return angkatan; }
    public String getStatusAktif()  { return statusAktif; }

    public void setStatusAktif(String statusAktif) { this.statusAktif = statusAktif; }

    @Override
    public String toString() {
        return "Mahasiswa{" + nim + " - " + namaLengkap +
               ", angkatan=" + angkatan + ", status=" + statusAktif + "}";
    }
}
