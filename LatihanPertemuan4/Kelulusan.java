package LatihanPertemuan4;

import java.util.Scanner;

public class Kelulusan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        double nilai = input.nextDouble();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid. Harap masukkan antara 0 dan 100.");
        } else {
            char grade;

            if (nilai >= 85) {
                grade = 'A';
            } else if (nilai >= 70) {
                grade = 'B';
            } else if (nilai >= 55) {
                grade = 'C';
            } else if (nilai >= 40) {
                grade = 'D';
            } else {
                grade = 'E';
            }

            System.out.println("Grade: " + grade);

            switch (grade) {
                case 'A':
                    System.out.println("Rekomendasi: Pertahankan posisi!");
                    break;
                case 'B':
                    System.out.println("Rekomendasi: Tingkatkan lagi!");
                    break;
                case 'C':
                    System.out.println("Rekomendasi: Belajar lebih giat lagi");
                    break;
                case 'D':
                    System.out.println("Rekomendasi: Harus remedial!");
                    break;
                default:
                    System.out.println("Rekomendasi: Tidak lulus!");
            }
        }

        input.close();
    }
}