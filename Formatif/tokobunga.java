import java.util.Scanner;

public class formatif1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char transaksiLagi;

        do {
            System.out.println("\nTOKO BUNGA \"MAWAR INDAH\"");
            System.out.println("=".repeat(25));

            System.out.print("Masukkan jumlah data (max 3): ");
            int n = input.nextInt();
            input.nextLine();

            String[] kode = new String[n];
            String[] namaBunga = new String[n];
            int[] harga = new int[n];
            int[] banyak = new int[n];
            int[] subtotal = new int[n];
            int totalBanyak = 0;
            int totalHarga = 0;

            for (int i = 0; i < n; i++) {
                System.out.println("\nData ke-" + (i + 1));
                System.out.print("Kode paket [A/B/C]: ");
                kode[i] = input.nextLine();

                if (kode[i].equals("A")) {
                    namaBunga[i] = "Mawar Merah";
                    harga[i] = 200000;
                } else if (kode[i].equals("B")) {
                    namaBunga[i] = "Mawar Putih";
                    harga[i] = 250000;
                } else if (kode[i].equals("C")) {
                    namaBunga[i] = "Mawar Kuning";
                    harga[i] = 180000;
                } else {
                    namaBunga[i] = "Kode Salah";
                    harga[i] = 0;
                }

                System.out.print("Banyak pesanan: ");
                banyak[i] = input.nextInt();
                input.nextLine();

                subtotal[i] = harga[i] * banyak[i];
                totalHarga += subtotal[i];
                totalBanyak += banyak[i];
            }

            // Bagian Struk
            System.out.println("\n*** STRUK PEMBELIAN ***");
            System.out.println("No Kode Nama Bunga\tHarga\tBanyak\tSubtotal");
            for (int i = 0; i < n; i++) {
                System.out.println((i + 1) + "  " + kode[i] + "    " + namaBunga[i] + "\t" + harga[i] + "\t" + banyak[i] + "\t" + subtotal[i]);
            }
            System.out.println("-------------------------------------------------");
            
            String bonus = (totalBanyak > 3) ? "Kartu Ucapan (karena ada pesanan >3)" : "-";
            int pajak = (int) (0.1 * totalHarga);
            int grandTotal = totalHarga + pajak;

            System.out.println("Total       : Rp " + totalHarga);
            System.out.println("Bonus       : " + bonus);
            System.out.println("Pajak 10%   : Rp " + pajak);
            System.out.println("Grand Total : Rp " + grandTotal);
            
            System.out.print("Uang Bayar  : Rp ");
            int uangBayar = input.nextInt();
            int uangKembali = uangBayar - grandTotal;
            System.out.println("Uang Kembali: Rp " + uangKembali);

            System.out.print("\nTransaksi lagi [Y/T]? ");
            transaksiLagi = input.next().charAt(0);
            input.nextLine();

        } while (transaksiLagi == 'Y' || transaksiLagi == 'y');

        System.out.println("Terima kasih!");
        input.close();
    }
}