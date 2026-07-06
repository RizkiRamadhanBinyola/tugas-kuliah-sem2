
import java.util.Scanner;

public class tokoAlat {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        int hargaBuku = 5000;
    
        System.out.print ("Masukan Nama anda : ");
        String namaPembeli = input.nextLine();

        System.out.print("Masukan Jumlah Buku : ");
        int jumlahBuku = input.nextInt();

        int total = jumlahBuku * hargaBuku;

        System.out.println("=".repeat(15) + "TOTAL" + "=".repeat(15));
        System.out.println("Nama Anda : " + namaPembeli);
        System.out.println("Jumlah Buku : " + jumlahBuku);
        System.out.println("=".repeat(6) + " Total Belanja : " + total + " " + "=".repeat(6));
        input.close();
    }
}
