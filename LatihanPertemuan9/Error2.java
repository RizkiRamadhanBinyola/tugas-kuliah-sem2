import java.util.Scanner;

public class Error2 {
	public static void main(String[] args) {
		try {
			System.out.println(10 / 0);
		} catch (Exception e) {
			System.out.println("Terjadi error!");
		}
		
		// Sekarang dengan penangan error try catch maka error dapat diketahui penyebabnya 
	}
}