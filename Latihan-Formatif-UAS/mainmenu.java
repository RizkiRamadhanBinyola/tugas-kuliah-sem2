import java.util.Scanner;

// Class utama program
public class MainMenu {

    public static void main(String[] args) {

        // Membuat objek Scanner
        Scanner input = new Scanner(System.in);

        try {

            // Input nama mahasiswa
            System.out.print("Masukkan Nama : ");
            String nama = input.nextLine();

            // Input NIM mahasiswa
            System.out.print("Masukkan NIM : ");
            String nim = input.nextLine();

            // Membuat object Mahasiswa
            Mahasiswa mhs = new Mahasiswa(nama, nim);

            // Menampilkan data mahasiswa
            mhs.tampilkan();

            System.out.println();

            // Memanggil method overloading
            mhs.info();
            mhs.info("Sistem Informasi");

            System.out.println();

            // Membuat object DataManager
            DataManager dm = new DataManager();

            // Memanggil method biasa
            dm.simpan();

            // Memanggil method overloading
            dm.simpan("mahasiswa.txt");

        }

        // Menangani error
        catch (Exception e) {

            System.out.println("Terjadi Error!");
            System.out.println(e.getMessage());

        }

        // Selalu dijalankan
        finally {

            System.out.println("Program Selesai.");

        }

    }
}