import java.util.Scanner;

public class coba {    
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            // Mulai program
            System.out.print("Masukan Waktu (Pagi/Siang/Malam): ");
            String Waktu = input.nextLine();

            // Mulai Kondisi
            if (Waktu.equalsIgnoreCase("Pagi")) {
                System.out.println("Selamat Pagi");
            } else {
                System.out.println("Selamat " + Waktu + "!");
            }
            
            input.close();
        } 
}
