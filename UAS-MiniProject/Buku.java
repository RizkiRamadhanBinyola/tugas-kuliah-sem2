// Class Buku pake variabel public biar ringkas gausah pake getter/setter
public class Buku {
    public String idBuku, judul, penulis;
    public int stok; // Diubah dari tahun ke stok sesuai modul A2

    // CONSTRUCTOR 1: Konstruktor utama objek Buku
    public Buku(String idBuku, String judul, String penulis, int stok) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    // CONSTRUCTOR 2: Memenuhi syarat "Minimal 2 constructor berbeda"
    public Buku() {
        this.idBuku = "";
        this.judul = "";
        this.penulis = "";
        this.stok = 0;
    }
}