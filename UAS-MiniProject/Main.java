import java.util.*;

public class Main {
    static ArrayList<Buku> daftarBuku = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        loadDariFileAwal(); 

        // Bikin Thread Daemon buat auto-save otomatis di background tiap 10 detik
        Thread autoSave = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        Thread.sleep(10000); // Diubah ke 10 detik sesuai ketentuan silabus
                        FileHelper.simpanKeFile(daftarBuku, true); // Memanggil method overloading
                    }
                } catch (InterruptedException e) {
                    // abaikan aja jika thread background close mendadak
                }
            }
        });
        autoSave.setDaemon(true); 
        autoSave.start();         

        int pilihan = 0;

        System.out.println("=========================================");
        System.out.println("       TUGAS UAS - SISTEM DATA BUKU      ");
        System.out.println("=========================================");

        do {
            System.out.println("\nMENU UTAMA:\n1. Tambah Buku\n2. Lihat Semua\n3. Edit Buku\n4. Hapus Buku\n5. Cari Buku\n6. Keluar");
            System.out.print("Pilih menu (1-6): ");
            
            try {
                pilihan = input.nextInt();
                input.nextLine(); // bersihin enter buffer

                if (pilihan == 1) {
                    tambahBuku();
                } else if (pilihan == 2) {
                    lihatBuku();
                } else if (pilihan == 3) {
                    editBuku();
                } else if (pilihan == 4) {
                    hapusBuku();
                } else if (pilihan == 5) {
                    cariBuku();
                } else if (pilihan == 6) {
                    FileHelper.simpanKeFile(daftarBuku); 
                    System.out.println("Keluar program... Data aman disave!");
                } else {
                    System.out.println("Pilihan tidak ada di menu!");
                }
            } catch (InputMismatchException e) {
                // Menangkap exception salah input format sesuai ketentuan modul
                System.out.println("Exception: Input harus berupa angka! (try-catch)");
                input.nextLine(); // clear buffer
                pilihan = 0;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                pilihan = 0;
            }
        } while (pilihan != 6);
    }

    // Meload data awal dengan memanfaatkan Method Overloading (dummy/wrapper internal)
    static void loadDariFileAwal() {
        FileHelper.loadDariFile(daftarBuku);
    }

    static void tambahBuku() {
        System.out.print("ID Buku/Kode: "); String idBuku = input.nextLine();
        System.out.print("Judul        : "); String judul = input.nextLine();
        System.out.print("Pengarang    : "); String penulis = input.nextLine();
        System.out.print("Stok         : "); int stok = input.nextInt();
        
        // Validasi aturan bisnis: Stok tidak boleh negatif
        if (stok < 0) {
            throw new IllegalArgumentException("Stok harus berupa angka positif!");
        }
        
        daftarBuku.add(new Buku(idBuku, judul, penulis, stok));
        System.out.println("Buku berhasil ditambahkan!");
    }

    static void lihatBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Data masih kosong bro.");
            return;
        }
        System.out.println("-------------------------------------------------------------------");
        // Menggunakan printf sesuai trik cetak tabel rapi dari modul console
        System.out.printf("%-12s | %-25s | %-15s | %-5s\n", "KODE", "JUDUL", "PENGARANG", "STOK");
        System.out.println("-------------------------------------------------------------------");
        for (Buku b : daftarBuku) {
            System.out.printf("%-12s | %-25s | %-15s | %-5d\n", b.idBuku, b.judul, b.penulis, b.stok);
        }
        System.out.println("-------------------------------------------------------------------");
    }

    static void editBuku() {
        System.out.print("Masukkan Kode Buku yang mau diedit: ");
        String idBuku = input.nextLine();
        for (Buku b : daftarBuku) {
            if (b.idBuku.equalsIgnoreCase(idBuku)) {
                System.out.print("Judul Baru    : "); b.judul = input.nextLine();
                System.out.print("Pengarang Baru: "); b.penulis = input.nextLine();
                System.out.print("Stok Baru     : "); int stokBaru = input.nextInt();
                
                if (stokBaru < 0) {
                    throw new IllegalArgumentException("Stok harus berupa angka positif!");
                }
                b.stok = stokBaru;
                System.out.println("Data mahasiswa berhasil diperbarui!");
                return;
            }
        }
        System.out.println("Error: Kode buku tidak ditemukan!");
    }

    static void hapusBuku() {
        System.out.print("Masukkan Kode Buku yang mau dihapus: ");
        String idBuku = input.nextLine();
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (daftarBuku.get(i).idBuku.equalsIgnoreCase(idBuku)) {
                daftarBuku.remove(i);
                System.out.println("Buku berhasil dihapus!");
                return;
            }
        }
        System.out.println("Error: Kode buku tidak ditemukan!");
    }

    static void cariBuku() {
        System.out.print("Masukkan Kode Buku: ");
        String kode = input.nextLine();
        for (Buku b : daftarBuku) {
            if (b.idBuku.equalsIgnoreCase(kode)) {
                System.out.println("Detail Buku -> Kode: " + b.idBuku + " | Judul: " + b.judul + " | Pengarang: " + b.penulis + " | Stok: " + b.stok);
                return;
            }
        }
        System.out.println("Buku tidak ditemukan");
    }
}