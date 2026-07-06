import java.util.Scanner;

public class Error3 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int a = s.nextInt();
		int b = s.nextInt();

		System.out.println(a / b);

		// Tidak ada keterangan input contoh system.out.println("Masukan bilangan a : ")
		// Sehingga membuat user bingung bagaimana menginputnya
		// Dan juga tidak terdapat penanganan error ketika logika aritmatika inputnya adalah 0
	}		
}