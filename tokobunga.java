import java.util.Scanner;

public class tokobunga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Header
        System.out.println("=".repeat(25));
        System.out.println("TOKO BUNGA MAWAR INDAH");
        System.out.println("=".repeat(25));

        System.out.print("Masukkan jumlah data (maksimal 3): ");
        int jumlahData = input.nextInt();

        if (jumlahData > 3) {
            System.out.println("Jumlah data maksimal hanya bisa 3");
            return;
        }

        String kode, namaBunga;
        int harga = 0, banyak;
        int totalSemua = 0;

        for (int i = 1; i <= jumlahData; i++) {
            System.out.println("Data ke-" + i);

            System.out.print("Masukkan kode paket (A/B/C): ");
            kode = input.next();

            System.out.print("Masukkan banyak pesanannya : ");
            banyak = input.nextInt();

            if (kode.equals("A")) {
                namaBunga = "Mawar Merah";
                harga = 200000;
            } else if (kode.equals("B")) {
                namaBunga = "Mawar Putih";
                harga = 250000;
            } else if (kode.equals("C")) {
                namaBunga = "Mawar Kuning";
                harga = 180000;
            } else {
                namaBunga = "Tidak diketahui";
                harga = 0;
            }

            int total = harga * banyak;
            totalSemua += total;

            System.out.println("Nama Bunga : " + namaBunga);
            System.out.println("Harga      : Rp " + harga);
            System.out.println("Total      : Rp " + total);
        }

        System.out.println("=".repeat(25));
        System.out.println("Total Semua Pembelian : Rp " + totalSemua);
        System.out.println("=".repeat(25));

        input.close();
    }
}