import java.io.*;
import java.util.ArrayList;

public class FileHelper {
    private static final String namaFile = "backup_buku.txt";

    // METHOD 1: Simpan data utama
    public static void simpanKeFile(ArrayList<Buku> daftarBuku) {
        FileWriter fw = null;
        PrintWriter pw = null;
        try {
            fw = new FileWriter(namaFile);
            pw = new PrintWriter(fw);
            for (Buku b : daftarBuku) {
                pw.println(b.idBuku + "," + b.judul + "," + b.penulis + "," + b.stok);
            }
        } catch (IOException e) {
            System.out.println("Gagal menulis data ke file!");
        } finally {
            // Memenuhi syarat komponen "try-catch-finally" wajib
            if (pw != null) pw.close();
        }
    }

    // METHOD 2: Memenuhi syarat "Method Overloading" (Nama sama, parameter beda)
    public static void simpanKeFile(ArrayList<Buku> daftarBuku, boolean isAutoSave) {
        simpanKeFile(daftarBuku);
        if (isAutoSave) {
            // Menggunakan hiasan \r sesuai instruksi spesial agar tidak banjir teks
            System.out.print("\r[Auto-Save] Backup buku.txt diperbarui\nPilih menu (1-6): ");
        }
    }

    // Fungsi membaca data lama dari file txt pas program dinyalakan
    public static void loadDariFile(ArrayList<Buku> daftarBuku) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(namaFile));
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] p = baris.split(",");
                if (p.length == 4) {
                    daftarBuku.add(new Buku(p[0], p[1], p[2], Integer.parseInt(p[3])));
                }
            }
        } catch (Exception e) {
            // Dikosongkan biar kalau file belum ada di awal, program tidak crash
        } finally {
            try {
                if (br != null) br.close();
            } catch (IOException e) {
                // penanganan close file
            }
        }
    }
}