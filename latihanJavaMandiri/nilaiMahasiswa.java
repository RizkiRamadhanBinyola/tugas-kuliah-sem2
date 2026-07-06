import java.util.Scanner;

public class nilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Nama Mahasiswa : ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Masukan Nilai Tugas : ");
        double nilaiTugas = input.nextDouble();

        System.out.print("Masukan Nilai UTS : ");
        double nilaiUTS = input.nextDouble();

        System.out.print("Masukan Nilai UAS : ");
        double nilaiUAS = input.nextDouble();

        double RataRata = (nilaiTugas + nilaiUTS + nilaiUAS) / 3;

        System.out.println("=".repeat(10) + " Nilai Rata Rata " + "=".repeat(10));
        System.out.println("Nama Mahasiswa : " + namaMahasiswa);
        System.out.println("Nilai Tugas : " + nilaiTugas);
        System.out.println("Nilai UTS : " + nilaiUTS);
        System.out.println("Nilai UAS : " + nilaiUAS);
        System.out.printf("Nilai Rata Rata : %.2f%n", RataRata);
        System.out.println("=".repeat(37));

    }
}
