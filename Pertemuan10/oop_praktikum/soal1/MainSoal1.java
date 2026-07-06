package soal1;

public class MainSoal1 {
    public static void main(String[] args) {
        // Membuat objek Buku
        Buku b1 = new Buku("Clean Code", "Robert C. Martin", 2008, 431);
        Buku b2 = new Buku("Pemrograman Java", "Budi Raharjo", 2020, 320);

        // Membuat objek Anggota
        Anggota a1 = new Anggota("Budi Santoso", "ANG-001", "Sistem Informasi");
        Anggota a2 = new Anggota("Ani Rahayu",   "ANG-002", "Teknik Informatika");

        // Menampilkan data
        System.out.println("=== Data Buku ===");
        System.out.println(b1);
        System.out.println(b2);

        System.out.println("\n=== Data Anggota ===");
        System.out.println(a1);
        System.out.println(a2);
    }
}

