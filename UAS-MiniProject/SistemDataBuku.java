import java.util.Scanner;

// CLASS 1: BUKU (entitas)
class Buku {

    String kodeBuku, judul, pengarang;
    int stok;

    // constructor 1: tanpa stok (default 0)
    public Buku(String kodeBuku, String judul, String pengarang) {
        this(kodeBuku, judul, pengarang, 0);
    }

    // constructor 2 (overloading): dengan stok
    public Buku(String kodeBuku, String judul, String pengarang, int stok) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.pengarang = pengarang;
        this.stok = stok;
    }

    public void tampilkanData() {
        System.out.println("Kode: " + kodeBuku + " | Judul: " + judul
                + " | Pengarang: " + pengarang + " | Stok: " + stok);
    }
}

// CLASS 2: DATABUKU (data manager, pakai array)
class DataBuku {

    Buku[] daftarBuku = new Buku[50];
    int jumlahBuku = 0;

    public void tambahBuku(Buku b) {

        if (jumlahBuku >= daftarBuku.length) {
            System.out.println("Data buku sudah penuh.");
            return;
        }

        // Cek apakah kode buku sudah digunakan
        if (cariIndex(b.kodeBuku) != -1) {
            System.out.println("Gagal! Kode buku '" + b.kodeBuku + "' sudah digunakan.");
            return;
        }

        daftarBuku[jumlahBuku] = b;
        jumlahBuku++;

        System.out.println("Buku berhasil ditambahkan!");
    }

    public void tampilkanSemuaBuku() {
        if (jumlahBuku == 0) {
            System.out.println("Belum ada data buku.");
            return;
        }
        for (int i = 0; i < jumlahBuku; i++) {
            daftarBuku[i].tampilkanData();
        }
    }

    // Mengembalikan objek Buku berdasarkan indeksnya agar mempermudah editBukuMenu
    public Buku getBukuAt(int index) {
        if (index >= 0 && index < jumlahBuku) {
            return daftarBuku[index];
        }
        return null;
    }

    public void editBuku(String kode, String judulBaru, String pengarangBaru, int stokBaru) {
        int i = cariIndex(kode);
        if (i == -1) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }
        daftarBuku[i].judul = judulBaru;
        daftarBuku[i].pengarang = pengarangBaru;
        daftarBuku[i].stok = stokBaru;
        System.out.println("Data buku berhasil diubah!");
    }

    public void hapusBuku(String kode) {
        int i = cariIndex(kode);
        if (i == -1) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }
        for (int j = i; j < jumlahBuku - 1; j++) {
            daftarBuku[j] = daftarBuku[j + 1];
        }
        daftarBuku[--jumlahBuku] = null;
        System.out.println("Buku berhasil dihapus!");
    }

    // overloading: cari berdasarkan judul
    public void cariBuku(String judul) {
        boolean ketemu = false;
        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].judul.toLowerCase().contains(judul.toLowerCase())) {
                daftarBuku[i].tampilkanData();
                ketemu = true;
            }
        }
        if (!ketemu) {
            System.out.println("Buku tidak ditemukan.");
        }
    }

    // overloading: cari berdasarkan kode
    public void cariBuku(String kode, boolean exact) {
        int i = cariIndex(kode);
        if (i == -1) {
            System.out.println("Buku tidak ditemukan."); 
        }else {
            daftarBuku[i].tampilkanData();
        }
    }

    public int cariIndex(String kode) {
        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].kodeBuku.equalsIgnoreCase(kode)) {
                return i;
            }
        }
        return -1;
    }
}

// CLASS 3: SISTEMDATABUKU (menu utama)
public class SistemDataBuku {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataBuku dataBuku = new DataBuku();
        boolean lanjut = true;

        System.out.println("=== SISTEM DATA BUKU ===");

        while (lanjut) {
            System.out.println("\n1.Tambah 2.Lihat 3.Edit 4.Hapus 5.Cari 6.Keluar");
            System.out.print("Pilih menu: ");

            int pilihan;
            try {
                pilihan = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka 1-6!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    tambahBukuMenu(input, dataBuku);
                    break;
                case 2:
                    dataBuku.tampilkanSemuaBuku();
                    break;
                case 3:
                    editBukuMenu(input, dataBuku);
                    break;
                case 4:
                    System.out.print("Kode buku yang dihapus: ");
                    dataBuku.hapusBuku(input.nextLine());
                    break;
                case 5:
                    cariBukuMenu(input, dataBuku);
                    break;
                case 6:
                    System.out.println("Terima kasih!");
                    lanjut = false;
                    break;
                default:
                    System.out.println("Pilihan tidak ada di menu.");
            }
        }
        input.close();
    }

    public static void tambahBukuMenu(Scanner input, DataBuku dataBuku) {
        System.out.print("Kode: ");
        String kode = input.nextLine();

        if (dataBuku.cariIndex(kode) != -1) {
            System.out.println("Gagal! Kode buku '" + kode + "' sudah digunakan.");
            return;
        }

        try {
            System.out.print("Judul: ");
            String judul = input.nextLine();
            System.out.print("Pengarang: ");
            String pengarang = input.nextLine();
            System.out.print("Stok: ");
            int stok = Integer.parseInt(input.nextLine().trim());

            dataBuku.tambahBuku(new Buku(kode, judul, pengarang, stok));
        } catch (NumberFormatException e) {
            System.out.println("Stok harus angka! Gagal ditambahkan.");
        }
    }

    public static void editBukuMenu(Scanner input, DataBuku dataBuku) {
        System.out.print("Kode buku yang diedit: ");
        String kode = input.nextLine();

        int index = dataBuku.cariIndex(kode);
        if (index == -1) {
            System.out.println("Buku dengan kode '" + kode + "' tidak ditemukan. Kembali ke menu utama.");
            return;
        }

        // Mengambil data buku lama agar bisa dipertahankan jika input baru dikosongkan
        Buku bukuLama = dataBuku.getBukuAt(index);

        // Menampilkan NOTED di sini agar terbaca sebelum user mengetik
        System.out.println("Noted : Jika ada yang tidak ingin diubah kosongkan (langsung Enter) saja.");

        try {
            System.out.print("Judul baru: ");
            String judulInput = input.nextLine().trim();
            // Jika kosong, gunakan judul lama
            String judulFinal = judulInput.isEmpty() ? bukuLama.judul : judulInput;

            System.out.print("Pengarang baru: ");
            String pengarangInput = input.nextLine().trim();
            // Jika kosong, gunakan pengarang lama
            String pengarangFinal = pengarangInput.isEmpty() ? bukuLama.pengarang : pengarangInput;

            System.out.print("Stok baru: ");
            String stokInput = input.nextLine().trim();
            int stokFinal;

            // Jika input stok kosong, gunakan stok lama. Jika diisi, lakukan parsing angka.
            if (stokInput.isEmpty()) {
                stokFinal = bukuLama.stok;
            } else {
                stokFinal = Integer.parseInt(stokInput);
            }

            // Kirim data final (bisa data baru atau data lama yang dipertahankan) ke data manager
            dataBuku.editBuku(kode, judulFinal, pengarangFinal, stokFinal);

        } catch (NumberFormatException e) {
            System.out.println("Stok harus berupa angka! Gagal diubah.");
        }
    }

    public static void cariBukuMenu(Scanner input, DataBuku dataBuku) {
        System.out.println("Cari berdasarkan: 1.Judul 2.Kode");
        try {
            int pilih = Integer.parseInt(input.nextLine().trim());
            if (pilih == 1) {
                System.out.print("Judul: ");
                dataBuku.cariBuku(input.nextLine());
            } else if (pilih == 2) {
                System.out.print("Kode: ");
                dataBuku.cariBuku(input.nextLine(), true);
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input harus angka 1 atau 2.");
        }
    }
}
