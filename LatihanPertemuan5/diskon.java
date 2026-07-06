import java.util.Scanner;

public class Diskon {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Abah Zuppa");
        System.out.println("----------");

        System.out.print("Nama pelanggan : ");
        String nama = input.nextLine();

        System.out.print("Jumlah barang : ");
        int jumlah = input.nextInt();

        int hargaBarang = 200000;
        double totalHarga = hargaBarang * jumlah;

        double diskon = 0;
        double totalBayar;

        if (totalHarga >= 100000) {
            diskon = totalHarga * 0.10;
            totalBayar = totalHarga - diskon;

            System.out.println("Pelanggan : " + nama);
            System.out.println("Total Harga : " + totalHarga);
            System.out.println("Diskon (10%) : " + diskon);
            System.out.println("Total Bayar : " + totalBayar);

        } else {
            totalBayar = totalHarga;

            System.out.println("Pelanggan : " + nama);
            System.out.println("Total Harga : " + totalHarga);
            System.out.println("Tidak mendapatkan diskon");
            System.out.println("Total Bayar : " + totalBayar);
        }

        input.close();
    }
}