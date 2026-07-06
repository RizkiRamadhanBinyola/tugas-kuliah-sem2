import java.util.scanner;

public class kelulusan {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Masukan nilai dari (0-100)");
		double nilai = input.nextDouble();

		if (nilai >= 65) {
			System.out.print("LULUS");
		} else {
			System.out.print("TIDAK LULUS");
		}
	}
}