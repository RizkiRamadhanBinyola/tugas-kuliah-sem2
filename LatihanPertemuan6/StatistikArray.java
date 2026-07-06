import java.util.Scanner;

public class StatistikArray {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int n = 5;
		double[] data = new double[n];

		System.out.println("Masukan " + n + " bilangan : ");
		for(int i = 0; i < data.length; i++) {
			System.out.print("Data ke-" + (i+1) + " : ");
			data[i] = input.nextDouble();
		}		

		double jumlah = 0;
		for(int i = 0; i < data.length; i++) {
			jumlah = jumlah + data[i];
		}
		
		double range = jumlah / data.length;
		System.out.println("Jumlah : " + jumlah);
		System.out.println("Rata Rata : " + range);
		input.close();
	}
}