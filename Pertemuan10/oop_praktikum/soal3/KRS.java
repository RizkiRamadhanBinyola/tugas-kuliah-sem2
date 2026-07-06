package soal3;

public class KRS {
    private Mahasiswa  mahasiswa;
    private MataKuliah mataKuliah;
    private String     semester;    // contoh: "Genap 2025/2026"
    private String     nilaiAkhir;  // A/B/C/D/E — boleh null jika semester belum selesai

    public KRS(Mahasiswa mahasiswa, MataKuliah mataKuliah, String semester) {
        this.mahasiswa  = mahasiswa;
        this.mataKuliah = mataKuliah;
        this.semester   = semester;
        this.nilaiAkhir = null; // belum ada nilai saat pertama kali dibuat
    }

    public Mahasiswa  getMahasiswa()  { return mahasiswa; }
    public MataKuliah getMataKuliah() { return mataKuliah; }
    public String     getSemester()   { return semester; }
    public String     getNilaiAkhir() { return nilaiAkhir; }

    // Nilai bisa diisi nanti setelah semester selesai
    public void setNilaiAkhir(String nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }

    @Override
    public String toString() {
        String nilai = (nilaiAkhir == null) ? "(belum ada nilai)" : nilaiAkhir;
        return "KRS{" + mahasiswa.getNim() + " | " +
               mataKuliah.getKodeMK() + " - " + mataKuliah.getNamaMK() +
               " | " + semester + " | Nilai: " + nilai + "}";
    }
}
