package soal2;

public class MainSoal2 {
    public static void main(String[] args) {
        // Data menu
        Menu nasiGoreng = new Menu("Nasi Goreng", 15000, Menu.MAKANAN_BERAT);
        Menu eskrim     = new Menu("Es Krim",      8000, Menu.MAKANAN_RINGAN);
        Menu tehManis   = new Menu("Teh Manis",    5000, Menu.MINUMAN);

        // Pesanan mahasiswa
        Pesanan pesanan = new Pesanan("Budi Santoso");
        pesanan.tambahItem(new ItemPesanan(nasiGoreng, 2));
        pesanan.tambahItem(new ItemPesanan(tehManis,   1));
        pesanan.tambahItem(new ItemPesanan(eskrim,     1));

        System.out.println(pesanan);
    }
}
