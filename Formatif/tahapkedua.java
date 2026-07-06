
import java.util.Scanner;

public class tahapkedua {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulang;
        do {
            System.out.print("Masukan jumlah data (max 3) : ");
            int jumlahData = input.nextInt();
            input.nextLine();

            String[] kode = new String[jumlahData];
            String[] nama = new String[jumlahData];
            int[] harga = new int[jumlahData];
            int[] banyak = new int[jumlahData];

            System.out.println("=".repeat(15) + "INPUT DATA BARANG" + "=".repeat(15));
            for (int i = 0; i < jumlahData; i++) {
                System.out.println("Barang ke-" + (i + 1));

                System.out.println("Kode Barang (A/B/C) : ");
                kode[i] = input.nextLine().toUpperCase();

                if (kode[i].equals("A")) {
                    nama[i] = "Mawar Merah";
                    harga[i] = 200000;
                } else if (kode[i].equals("B")) {
                    nama[i] = "Mawar Putih";
                    harga[i] = 250000;
                } else if (kode[i].equals("C")) {
                    nama[i] = "Anggrek";
                    harga[i] = 350000;
                } else {
                    nama[i] = "Tidak Diketahui";
                    harga[i] = 0;
                }

                System.out.println("Banyak Barang : ");
                banyak[i] = input.nextInt();
                input.nextLine();
            }

            System.out.println("=".repeat(15) + "STRUK PEMBELIAN" + "=".repeat(15));
            System.out.println("No\tKode\tNama Bunga\tHarga\tBanyak\tSubtotal");
            System.out.println("--\t-----\t------------\t------\t------\t--------");

            int totalPembelian = 0;

            for (int i = 0; i < jumlahData; i++) {
                int subTotal = harga[i] * banyak[i];

                System.out.println((i + 1) + "\t" + kode[i] + "\t" + nama[i] + "\t" + harga[i] + "\t" + banyak[i] + "\t" + subTotal);

                totalPembelian += subTotal;
            }

            System.out.println("-".repeat(30));
            System.out.println("Total Pembelian : " + totalPembelian);

            int totalItem = 0;
            for (int i = 0; i < jumlahData; i++) {
                totalItem += banyak[i];
            }

            if (totalItem > 3) {
                System.out.println("Mendapat Kartu Ucapan");
            } else {
                System.out.println("Tidak Mendapat Kartu Ucapan");
            }

            int pajak = (totalPembelian * 10) / 100;
            int totalBayar = totalPembelian + pajak;

            System.out.println("Pajak (10%) : " + pajak);
            System.out.println("Grand Total : " + totalBayar);

            System.out.print("Masukan uang bayar : ");
            int uangBayar = input.nextInt();

            int uangKembali = uangBayar - totalBayar;
            System.out.println("Uang Kembali : " + uangKembali);

            System.out.print("Masukkan data lagi (Y/T) : ");
            ulang = input.next();

            input.nextLine();
            System.out.println(" ");
        } while (ulang.equalsIgnoreCase("Y"));
            System.out.println("Terima kasih!");
            input.close();
    }
}
