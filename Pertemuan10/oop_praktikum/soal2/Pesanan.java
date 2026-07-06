package soal2;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private String          namaPembeli;
    private List<ItemPesanan> daftarItem;
    private LocalDateTime   waktuPesan;
    private double          totalHarga;

    public Pesanan(String namaPembeli) {
        this.namaPembeli = namaPembeli;
        this.daftarItem  = new ArrayList<>();
        this.waktuPesan  = LocalDateTime.now();
        this.totalHarga  = 0;
    }

    // Tambah item ke pesanan dan update total
    public void tambahItem(ItemPesanan item) {
        daftarItem.add(item);
        totalHarga += item.getSubtotal();
    }

    public String            getNamaPembeli() { return namaPembeli; }
    public List<ItemPesanan> getDaftarItem()  { return daftarItem; }
    public LocalDateTime     getWaktuPesan()  { return waktuPesan; }
    public double            getTotalHarga()  { return totalHarga; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Pesanan ===\n");
        sb.append("Pembeli    : ").append(namaPembeli).append("\n");
        sb.append("Waktu      : ").append(waktuPesan).append("\n");
        sb.append("Item       :\n");
        for (ItemPesanan item : daftarItem) {
            sb.append("  - ").append(item).append("\n");
        }
        sb.append("Total      : Rp").append(totalHarga);
        return sb.toString();
    }
}
