package soal3;

public class MainSoal3 {
    public static void main(String[] args) {

        // --- Data Prodi ---
        Prodi prodiSI = new Prodi("SI", "Sistem Informasi", "Dr. Haryanto, M.Kom.");
        Prodi prodiTI = new Prodi("TI", "Teknik Informatika", "Dr. Sari, M.T.");

        // --- Data Dosen ---
        Dosen dosen1 = new Dosen("0012345678", "Budi Prasetyo", "S.Kom., M.T.", "Algoritma");
        Dosen dosen2 = new Dosen("0087654321", "Dewi Lestari",  "S.T., M.Kom.", "Basis Data");

        // --- Data Mahasiswa ---
        Mahasiswa budi = new Mahasiswa("23SI001", "Budi Santoso", 2023, Mahasiswa.AKTIF);
        Mahasiswa ani  = new Mahasiswa("23TI002", "Ani Rahayu",   2023, Mahasiswa.AKTIF);

        // --- Data MataKuliah ---
        MataKuliah alpro   = new MataKuliah("SI2101", "Algoritma dan Pemrograman", 3, prodiSI, dosen1);
        MataKuliah basdat  = new MataKuliah("SI2102", "Basis Data",                3, prodiSI, dosen2);
        // Dosen1 mengajar 2 mata kuliah (bisa)
        MataKuliah strukdat = new MataKuliah("SI2103", "Struktur Data",            3, prodiSI, dosen1);

        // ==============================================
        // Uji Kasus Validasi
        // ==============================================

        System.out.println("=== Uji Kasus a ===");
        // Budi (SI, 2023) mengambil Alpro dan Basis Data
        KRS krs1 = new KRS(budi, alpro,  "Genap 2025/2026");
        KRS krs2 = new KRS(budi, basdat, "Genap 2025/2026");
        System.out.println(krs1);
        System.out.println(krs2);

        System.out.println("\n=== Uji Kasus b ===");
        // Ani (TI, 2023) mengambil Alpro dari prodi SI → BISA
        KRS krs3 = new KRS(ani, alpro, "Genap 2025/2026");
        System.out.println(krs3);
        System.out.println("(Ani dari prodi TI mengambil MK dari prodi SI — berhasil)");

        System.out.println("\n=== Uji Kasus c ===");
        // Satu dosen mengajar 3 mata kuliah
        System.out.println(dosen1 + " mengajar:");
        System.out.println("  - " + alpro.getNamaMK());
        System.out.println("  - " + strukdat.getNamaMK());
        System.out.println("(Dosen sama bisa diacu oleh banyak MataKuliah)");

        System.out.println("\n=== Uji Kasus d ===");
        // Nilai Budi untuk Alpro masih kosong
        System.out.println("Nilai Budi untuk Alpro: " + krs1.getNilaiAkhir());
        // Setelah semester selesai, isi nilai
        krs1.setNilaiAkhir("A");
        System.out.println("Setelah semester selesai: " + krs1.getNilaiAkhir());
    }
}
