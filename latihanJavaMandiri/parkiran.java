import java.util.Scanner;
public class parkiran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tarifParkir = 2000;

        System.out.print("Masukan Nama Pengendara : ");
        String namaPengendara = input.nextLine();

        System.out.print("Lama Parkir : ");
        int lamaParkir = input.nextInt();

        int totalTarif = tarifParkir * lamaParkir;
        System.out.println("=".repeat(10) + " Struk Parkir " + "=".repeat(10));
        System.out.println("Nama Pengendara : " + namaPengendara);
        System.out.println("Lama Parkir : " + lamaParkir + " jam");
        System.out.println("Tarif Per Jam : Rp " + tarifParkir);
        System.out.println("Total Tarif : Rp " + totalTarif);
        System.out.println("=".repeat(25));
    }
}