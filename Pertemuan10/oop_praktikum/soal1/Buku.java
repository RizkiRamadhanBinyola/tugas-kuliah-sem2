package soal1;

public class Buku {
    private String judul;
    private String penulis;
    private int tahunTerbit;
    private int jumlahHalaman;

    public Buku(String judul, String penulis, int tahunTerbit, int jumlahHalaman) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.jumlahHalaman = jumlahHalaman;
    }

    public String getJudul()          { return judul; }
    public String getPenulis()        { return penulis; }
    public int getTahunTerbit()       { return tahunTerbit; }
    public int getJumlahHalaman()     { return jumlahHalaman; }

    public void setJudul(String judul)                { this.judul = judul; }
    public void setPenulis(String penulis)            { this.penulis = penulis; }
    public void setTahunTerbit(int tahunTerbit)       { this.tahunTerbit = tahunTerbit; }
    public void setJumlahHalaman(int jumlahHalaman)   { this.jumlahHalaman = jumlahHalaman; }

    @Override
    public String toString() {
        return "Buku{judul='" + judul + "', penulis='" + penulis +
               "', tahunTerbit=" + tahunTerbit +
               ", jumlahHalaman=" + jumlahHalaman + "}";
    }
}
