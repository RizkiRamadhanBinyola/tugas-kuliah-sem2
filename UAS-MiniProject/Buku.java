// Class Buku pake variabel public biar ringkas gausah pake getter/setter
public class Buku {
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