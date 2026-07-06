// Class untuk mengelola data
class DataManager {

    // Method biasa
    void simpan() {
        System.out.println("Data berhasil disimpan");
    }

    // Method Overloading
    void simpan(String namaFile) {
        System.out.println("Data disimpan ke file : " + namaFile);
    }
}