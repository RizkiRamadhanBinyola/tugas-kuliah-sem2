package soal1;

public class Anggota {
    private String namaLengkap;
    private String nomorAnggota; 
    private String programStudi;

    public Anggota(String namaLengkap, String nomorAnggota, String programStudi) {
        this.namaLengkap   = namaLengkap;
        this.nomorAnggota  = nomorAnggota;
        this.programStudi  = programStudi;
    }

    public String getNamaLengkap()   { return namaLengkap; }
    public String getNomorAnggota()  { return nomorAnggota; }
    public String getProgramStudi()  { return programStudi; }

    public void setNamaLengkap(String namaLengkap)    { this.namaLengkap = namaLengkap; }
    public void setNomorAnggota(String nomorAnggota)  { this.nomorAnggota = nomorAnggota; }
    public void setProgramStudi(String programStudi)  { this.programStudi = programStudi; }

    @Override
    public String toString() {
        return "Anggota{nama='" + namaLengkap + "', nomor='" + nomorAnggota +
               "', prodi='" + programStudi + "'}";
    }
}
