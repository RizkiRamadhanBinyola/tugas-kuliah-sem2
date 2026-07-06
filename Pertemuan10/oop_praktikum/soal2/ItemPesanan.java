package soal2;

// Mewakili satu baris menu dalam sebuah pesanan
public class ItemPesanan {
    private Menu   menu;
    private int    jumlah;
    private double subtotal; // dihitung otomatis: harga x jumlah

    public ItemPesanan(Menu menu, int jumlah) {
        this.menu     = menu;
        this.jumlah   = jumlah;
        this.subtotal = menu.getHarga() * jumlah;
    }

    public Menu   getMenu()     { return menu; }
    public int    getJumlah()   { return jumlah; }
    public double getSubtotal() { return subtotal; }

    public void setJumlah(int jumlah) {
        this.jumlah   = jumlah;
        this.subtotal = menu.getHarga() * jumlah; // hitung ulang
    }

    @Override
    public String toString() {
        return menu.getNamaMenu() + " x" + jumlah + " = Rp" + subtotal;
    }
}
