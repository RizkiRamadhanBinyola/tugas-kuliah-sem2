import java.util.Scanner;

public class dataDiri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Nama anda : ");
        String nama = input.nextLine();

        System.out.print("Masukan NIM anda : ");
        int nim = input.nextInt();

        input.nextLine();

        System.out.print("Masukan Program Studi anda : ");
        String prodi = input.nextLine();

        System.out.println("=".repeat(15) + " DATA DIRI " + "=".repeat(15));
        System.out.println("Nama Anda : " + nama + "!");
        System.out.println("NIM anda : " + nim);
        System.out.println("Program Studi : " + prodi);
        System.out.println("=".repeat(15) + " TERIMAKASIH " + "=".repeat(15));
        input.close();
    }
}