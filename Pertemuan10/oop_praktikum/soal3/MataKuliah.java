package soal3;

public class MataKuliah {
    private String kodeMK;    // contoh: "SI2101"
    private String namaMK;
    private int    sks;       // 2 atau 3
    private Prodi  prodi;     // prodi pengampu
    private Dosen  dosen;     // dosen pengampu

    public MataKuliah(String kodeMK, String namaMK, int sks,
                      Prodi prodi, Dosen dosen) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks    = sks;
        this.prodi  = prodi;
        this.dosen  = dosen;
    }

    public String    getKodeMK() { return kodeMK; }
    public String    getNamaMK() { return namaMK; }
    public int       getSks()    { return sks; }
    public Prodi     getProdi()  { return prodi; }
    public Dosen     getDosen()  { return dosen; }

    public void setDosen(Dosen dosen) { this.dosen = dosen; }

    @Override
    public String toString() {
        return "MataKuliah{" + kodeMK + " - " + namaMK +
               ", " + sks + " SKS, dosen=" + dosen + "}";
    }
}
