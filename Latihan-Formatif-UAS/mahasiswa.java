// Class Mahasiswa sebagai entitas/data utama
class Mahasiswa {

    // Atribut
    String nama;
    String nim;

    // Constructor 1 (tanpa parameter)
    Mahasiswa() {
        nama = "Belum Diisi";
        nim = "-";
    }

    // Constructor 2 (Overloading Constructor)
    Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    // Method untuk menampilkan data mahasiswa
    void tampilkan() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM  : " + nim);
    }

    // Method Overloading 1
    void info() {
        System.out.println("Data Mahasiswa");
    }

    // Method Overloading 2
    void info(String jurusan) {
        System.out.println("Jurusan : " + jurusan);
    }
}