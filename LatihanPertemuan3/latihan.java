package LatihanPertemuan3;

public class latihan {
    static void methodDataMahasiswa() {
        System.out.println("Menampilkan Data Mahasiswa");
    }

    static void methodNilaiMahasiswa() {
        System.out.println("Menampilkan Nilai Mahasiswa");
    }

    static void methodHitungRata() {
        System.out.println("Menghitung Rata-rata Nilai");
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Masukkan nama method");
            return;
        }

        switch (args[0]) {

            case "data":
                methodDataMahasiswa();
                break;

            case "nilai":
                methodNilaiMahasiswa();
                break;

            case "rata":
                methodHitungRata();
                break;

            default:
                System.out.println("Method tidak ditemukan");
        }
    }
}
