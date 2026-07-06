import java.io.*;
import java.util.*;

// Class Buku pake variabel public biar ringkas gausah pake getter/setter
class Buku {
    public String idBuku, judul, penulis;
    public int tahun;

    // Konstruktor utama objek Buku
    public Buku(String idBuku, String judul, String penulis, int tahun) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
    }
}

public class Main {
    // pake ArrayList dinamis biar manajemen data kode nya ringkas aja 
    static ArrayList<Buku> daftarBuku = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static String namaFile = "backup_buku.txt";

    public static void main(String[] args) {
        // Otomatis baca data lama dari file txt pas program baru dinyalakan
        loadDariFile(); 

        // Bikin Thread Daemon buat auto-save otomatis di background tiap 5 detik
        Thread autoSave = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        Thread.sleep(5000); // jeda nunggu 5 detik
                        simpanKeFile();     // jalanin fungsi save otomatis
                    }
                } catch (InterruptedException e) {
                    // abaikan aja kalau thread ketutup mendadak
                }
            }
        });
        autoSave.setDaemon(true); // set jadi daemon biar ikut mati pas program utama di-exit
        autoSave.start();         // nyalain thread backgroundnya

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
                    simpanKeFile(); // mastiin kalo data terakhir tersimpan sebelum keluar
                    System.out.println("Keluar program... Data aman disave!");
                } else {
                    System.out.println("Pilihan tidak ada di menu!");
                }
            } catch (Exception e) {
                System.out.println("Input salah woi, masukin angka!");
                input.nextLine(); // jaga jaga crash kalo user typo masukin huruf
                pilihan = 0;
            }
        } while (pilihan != 6);
    }

    // nambahin buku baru ke dalam list
    static void tambahBuku() {
        System.out.print("ID Buku: "); String idBuku = input.nextLine();
        System.out.print("Judul  : "); String judul = input.nextLine();
        System.out.print("Penulis: "); String penulis = input.nextLine();
        System.out.print("Tahun  : "); int tahun = input.nextInt();
        
        daftarBuku.add(new Buku(idBuku, judul, penulis, tahun));
        System.out.println("Buku berhasil ditambah!");
    }

    // nampilin semua isi daftar buku saat ini
    static void lihatBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Data masih kosong bro.");
            return;
        }
        System.out.println("--------------------------------------");
        for (Buku b : daftarBuku) {
            System.out.println("ID Buku: " + b.idBuku + " | Judul: " + b.judul + " | Penulis: " + b.penulis + " | Tahun: " + b.tahun);
        }
        System.out.println("--------------------------------------");
    }

    // ngubah data buku sesuai kecocokan ID Buku
    static void editBuku() {
        System.out.print("Masukkan ID Buku yang mau diedit: ");
        String idBuku = input.nextLine();
        for (Buku b : daftarBuku) {
            if (b.idBuku.equalsIgnoreCase(idBuku)) {
                System.out.print("Judul Baru  : "); b.judul = input.nextLine();
                System.out.print("Penulis Baru: "); b.penulis = input.nextLine();
                System.out.print("Tahun Baru  : "); b.tahun = input.nextInt();
                System.out.println("Data sukses diubah!");
                return;
            }
        }
        System.out.println("ID Buku tidak ketemu!");
    }

    // ngehapus data buku ArrayList otomatis ngerapiin susunan indeks
    static void hapusBuku() {
        System.out.print("Masukkan ID Buku yang mau dihapus: ");
        String idBuku = input.nextLine();
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (daftarBuku.get(i).idBuku.equalsIgnoreCase(idBuku)) {
                daftarBuku.remove(i);
                System.out.println("Buku berhasil dihapus!");
                return;
            }
        }
        System.out.println("ID Buku tidak ditemukan!");
    }

    // cari data buku sesuai kemiripan teks pada judul
    static void cariBuku() {
        System.out.print("Masukkan kata kunci judul: ");
        String kata = input.nextLine().toLowerCase();
        boolean ketemu = false;
        for (Buku b : daftarBuku) {
            if (b.judul.toLowerCase().contains(kata)) {
                System.out.println("Nemu -> ID Buku: " + b.idBuku + " | Judul: " + b.judul);
                ketemu = true;
            }
        }
        if (!ketemu) System.out.println("Buku ga ketemu.");
    }

    // Fungsi File IO 1: simpen seluruh data ke dalam file txt pake pemisah koma
    static void simpanKeFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaFile))) {
            for (Buku b : daftarBuku) {
                pw.println(b.idBuku + "," + b.judul + "," + b.penulis + "," + b.tahun);
            }
        } catch (IOException e) {
            System.out.println("Gagal menulis data ke file!");
        }
    }

    // Fungsi File IO 2: baca baris data isi file txt pas program baru dijalanin
    static void loadDariFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] p = baris.split(",");
                if (p.length == 4) {
                    daftarBuku.add(new Buku(p[0], p[1], p[2], Integer.parseInt(p[3])));
                }
            }
        } catch (Exception e) {
            // Sengaja dikosongin biar kalo file belum kbentuk di awal, program kagak crash
        }
    }
}