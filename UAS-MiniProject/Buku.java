// Class Entitas: Menyimpan data struktur objek Buku
public class Buku {
    public String idBuku, judul, penulis;
    public int stok;

    // CONSTRUCTOR 1: Konstruktor utama objek Buku
    public Buku(String idBuku, String judul, String penulis, int stok) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    // CONSTRUCTOR 2: Memenuhi syarat UAS "Minimal 2 constructor berbeda"
    public Buku() {
        this.idBuku = "";
        this.judul = "";
        this.penulis = "";
        this.stok = 0;
    }
}