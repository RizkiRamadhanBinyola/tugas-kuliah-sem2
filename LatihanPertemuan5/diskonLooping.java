import java.util.Scanner;

public class diskonLooping {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String ulang;

        do {
            System.out.println("Abah Zuppa");
            System.out.println("----------");

            System.out.print("Masukkan nama pelanggan : ");
            String nama = input.nextLine();

            System.out.print("Masukkan jumlah total belanja : ");
            double totalBelanja = input.nextDouble();

            double diskon = 0;

            if (totalBelanja >= 100000) {
                diskon = 0.1 * totalBelanja;
            }

            System.out.println("Pembeli : " + nama + " mendapatkan diskon " + diskon);

            double totalBayar = totalBelanja - diskon;

            System.out.println("Jumlah yang harus dibayar : " + totalBayar);

            // Tanya apakah ingin mengulang
            System.out.print("Masukkan data lagi (Y/T) : ");
            ulang = input.next();

            // Bersihkan buffer
            input.nextLine();
            System.out.println();

        } while (ulang.equalsIgnoreCase("Y"));

        System.out.println("Terima kasih telah belanja di Abah Zuppa");
        input.close();
    }
}