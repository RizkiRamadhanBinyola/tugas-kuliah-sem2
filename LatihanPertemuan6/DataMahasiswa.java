import java.util.Scanner;

public class DataMahasiswa {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);        
		System.out.print("Masukkan jumlah data: ");
	        int n = input.nextInt();
		input.nextLine();
		String[] data = new String[n];

		System.out.println("Masukan " + n + " bilangan : ");
		for(int i = 0; i < data.length; i++) {
			System.out.print("Data ke-" + (i+1) + ": ");
			data[i] = input.nextLine();
		}		

		System.out.println("Daftar Mahasiswa : ");
		for(int i = 0; i < data.length; i++) {
			System.out.println("Data ke-" + (i+1) + ": " + data[i]);
		}
	}
}
	