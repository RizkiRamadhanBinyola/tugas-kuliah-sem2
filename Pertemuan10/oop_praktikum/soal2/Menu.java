package soal2;

public class Menu {
    // 3 pilihan kategori yang diperbolehkan
    public static final String MAKANAN_BERAT  = "Makanan Berat";
    public static final String MAKANAN_RINGAN = "Makanan Ringan";
    public static final String MINUMAN        = "Minuman";

    private String namaMenu;
    private double harga;
    private String kategori;

    public Menu(String namaMenu, double harga, String kategori) {
        this.namaMenu  = namaMenu;
        this.harga     = harga;
        this.kategori  = kategori;
    }

    public String getNamaMenu() { return namaMenu; }
    public double getHarga()    { return harga; }
    public String getKategori() { return kategori; }

    public void setNamaMenu(String namaMenu) { this.namaMenu = namaMenu; }
    public void setHarga(double harga)       { this.harga = harga; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    @Override
    public String toString() {
        return "Menu{nama='" + namaMenu + "', harga=" + harga +
               ", kategori='" + kategori + "'}";
    }
}
