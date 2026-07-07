import java.io.*;
import java.util.ArrayList;

// Class Data Manager: Mengatur simpan dan load file text (I/O)
public class FileHelper {
    private static final String namaFile = "backup_buku.txt";

    // METHOD 1: Simpan data utama (Menggunakan Try-With-Resources agar ringkas)
    public static void simpanKeFile(ArrayList<Buku> daftarBuku) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaFile))) {
            for (Buku b : daftarBuku) {
                pw.println(b.idBuku + "," + b.judul + "," + b.penulis + "," + b.stok);
            }
        } catch (IOException e) {
            System.out.println("Exception: Gagal mencadangkan data ke file!");
        }
    }

    // METHOD 2: Method Overloading dengan parameter berbeda untuk fitur Auto-Save
    public static void simpanKeFile(ArrayList<Buku> daftarBuku, boolean isAutoSave) {
        simpanKeFile(daftarBuku);
        
        // Jika sedang tidak mengisi input scanner, tampilkan notifikasi di background
        if (isAutoSave && !Main.isLagiInput) {
            System.out.print("\r[Auto-Save] Data berhasil di-backup ke " + namaFile + "\nPilih menu (1-6): ");
        }
    }

    // Fungsi membaca data saat aplikasi pertama kali dijalankan
    public static void loadDariFile(ArrayList<Buku> daftarBuku) {
        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] p = baris.split(",");
                if (p.length == 4) {
                    daftarBuku.add(new Buku(p[0], p[1], p[2], Integer.parseInt(p[3])));
                }
            }
        } catch (FileNotFoundException e) {
            // Sengaja diabaikan agar tidak error saat pertama kali run (file belum terbentuk)
        } catch (IOException e) {
            System.out.println("Exception: Gagal memuat data lama!");
        }
    }
}