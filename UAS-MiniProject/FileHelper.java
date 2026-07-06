import java.io.*;
import java.util.ArrayList;

public class FileHelper {
    private static final String namaFile = "backup_buku.txt";

    // Fungsi File IO 1: simpen seluruh data ke dalam file txt pake pemisah koma
    public static void simpanKeFile(ArrayList<Buku> daftarBuku) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaFile))) {
            for (Buku b : daftarBuku) {
                pw.println(b.idBuku + "," + b.judul + "," + b.penulis + "," + b.tahun);
            }
        } catch (IOException e) {
            System.out.println("Gagal menulis data ke file!");
        }
    }

    // Fungsi File IO 2: baca baris data isi file txt pas program baru dijalanin
    public static void loadDariFile(ArrayList<Buku> daftarBuku) {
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