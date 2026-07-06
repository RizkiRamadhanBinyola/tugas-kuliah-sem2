import java.util.Scanner;

public class biayaFotocopy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hargaFotocopy = 200;

        System.out.print("Masukan Nama Anda : ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Masukkan jumlah halaman : ");
        int jumlahHalaman = input.nextInt();

        int total = hargaFotocopy * jumlahHalaman;

        System.out.println("==== STRUK PEMBAYARAN ====");        
        System.out.println("Nama Mahasiswa : " + namaMahasiswa);
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
        System.out.println("Total Biaya : " + total);
        System.out.println("=".repeat(25));
    }
}
