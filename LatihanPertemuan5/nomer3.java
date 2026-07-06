import java.util.Scanner;

public class nomer3 {
	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.println("Data Nilai Mahasiswa");
		System.out.println("_".repeat(20));
		System.out.println("");
		System.out.println("Masukan nama Mahasiswa : ");
		String nama = input.nextLine();

		System.out.println("Masukan Nilai Ujian : ");
		double nilai = input.nextDouble();

		System.out.println("Nama Mahasiswa : " + nama);
		System.out.println("Nilai Ujian	: " + nilai);

		if(nilai >= 80) {
			System.out.println("Grade : A");			
		} else if(nilai >= 75) {
			System.out.println("Grade : B");
		} else {
			System.out.println("Grade : C");
		}	
	}
}
		