import java.util.*;

// Class Main Menu: Mengatur jalannya aplikasi utama
public class Main {
    static ArrayList<Buku> daftarBuku = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    // Flag pengaman agar output thread auto-save tidak merusak tampilan ketikan scanner
    public static boolean isLagiInput = false; 

    public static void main(String[] args) {
        // Load data awal dari file text
        FileHelper.loadDariFile(daftarBuku); 

        // Multithreading: Thread Daemon berjalan paralel di background untuk backup tiap 10 detik
        Thread autoSave = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(10000); // 10 Detik
                    FileHelper.simpanKeFile(daftarBuku, true); 
                }
            } catch (InterruptedException e) {
                // Berhenti aman saat program utama di-close
            }
        });
        autoSave.setDaemon(true); 
        autoSave.start();

        int pilihan = 0;

        System.out.println("=========================================");
        System.out.println("           SISTEM DATA BUKU      ");
        System.out.println("=========================================");

        do {
            System.out.println("\nMENU UTAMA:\n1. Tambah Buku\n2. Lihat Semua\n3. Edit Buku\n4. Hapus Buku\n5. Cari Buku\n6. Keluar");
            System.out.print("Pilih menu (1-6): ");
            
            try {
                pilihan = input.nextInt();
                input.nextLine(); // Bersihkan buffer enter

                if (pilihan == 1) tambahBuku();
                else if (pilihan == 2) lihatBuku();
                else if (pilihan == 3) editBuku();
                else if (pilihan == 4) hapusBuku();
                else if (pilihan == 5) cariBuku();
                else if (pilihan == 6) {
                    FileHelper.simpanKeFile(daftarBuku); 
                    System.out.println("Keluar program... Semua data aman tersimpan!");
                } else {
                    System.out.println("Pilihan tidak ada di menu!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Exception: Input harus berupa angka pilihan menu!");
                input.nextLine(); // Clear buffer input salah
                pilihan = 0;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                pilihan = 0;
            }
        } while (pilihan != 6);
    }

    static void tambahBuku() {
        isLagiInput = true; 
        System.out.println("\n--- TAMBAH DATA BUKU ---");
        System.out.print("ID Buku/Kode : "); String idBuku = input.nextLine();
        System.out.print("Judul        : "); String judul = input.nextLine();
        System.out.print("Pengarang    : "); String penulis = input.nextLine();
        System.out.print("Stok         : "); int stok = input.nextInt();
        input.nextLine(); // Amankan buffer
        
        if (stok < 0) {
            isLagiInput = false;
            throw new IllegalArgumentException("Exception: Stok nya ga boleh bernilai negatif!");
        }
        
        daftarBuku.add(new Buku(idBuku, judul, penulis, stok));
        System.out.println("Buku berhasil ditambahkan der!");
        isLagiInput = false; 
    }

    // MODIFIKASI: Mengubah format tabel menjadi list sederhana non-tabel
    static void lihatBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Data buku masih kosong bre.");
            return;
        }
        System.out.println("\n--- DAFTAR SEMUA BUKU ---");
        int nomor = 1;
        for (Buku b : daftarBuku) {
            System.out.println(nomor + ". Kode: " + b.idBuku + " | Judul: " + b.judul + " | Pengarang: " + b.penulis + " | Stok: " + b.stok);
            nomor++;
        }
    }

    static void editBuku() {
        isLagiInput = true; 
        System.out.print("Masukkan Kode Buku yang mau diedit: ");
        String idBuku = input.nextLine();
        
        for (Buku b : daftarBuku) {
            if (b.idBuku.equalsIgnoreCase(idBuku)) {
                System.out.print("Judul Baru     : "); b.judul = input.nextLine();
                System.out.print("Pengarang Baru : "); b.penulis = input.nextLine();
                System.out.print("Stok Baru      : "); int stokBaru = input.nextInt();
                input.nextLine(); 
                
                if (stokBaru < 0) {
                    isLagiInput = false;
                    throw new IllegalArgumentException("Exception: Stok tidak boleh bernilai negatif!");
                }
                b.stok = stokBaru;
                System.out.println("Data buku berhasil diperbarui!");
                isLagiInput = false; 
                return;
            }
        }
        System.out.println("Error: Kode buku tidak ditemukan!");
        isLagiInput = false; 
    }

    static void hapusBuku() {
        isLagiInput = true;
        System.out.print("Masukkan Kode Buku yang mau dihapus: ");
        String idBuku = input.nextLine();
        
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (daftarBuku.get(i).idBuku.equalsIgnoreCase(idBuku)) {
                daftarBuku.remove(i);
                System.out.println("Buku berhasil dihapus!");
                isLagiInput = false;
                return;
            }
        }
        System.out.println("Error: Kode buku tidak ditemukan!");
        isLagiInput = false;
    }

    static void cariBuku() {
        isLagiInput = true;
        System.out.print("Masukkan Kode Buku: ");
        String kode = input.nextLine();
        
        for (Buku b : daftarBuku) {
            if (b.idBuku.equalsIgnoreCase(kode)) {
                System.out.println("Detail Buku -> Kode: " + b.idBuku + " | Judul: " + b.judul + " | Pengarang: " + b.penulis + " | Stok: " + b.stok);
                isLagiInput = false;
                return;
            }
        }
        System.out.println("Buku tidak ditemukan!");
        isLagiInput = false;
    }
}