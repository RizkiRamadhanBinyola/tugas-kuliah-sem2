package soal3;

public class Dosen {
    private String nidn;
    private String namaLengkap;
    private String gelarAkademik;  // contoh: "S.Kom., M.T."
    private String bidangKeahlian;

    public Dosen(String nidn, String namaLengkap,
                 String gelarAkademik, String bidangKeahlian) {
        this.nidn           = nidn;
        this.namaLengkap    = namaLengkap;
        this.gelarAkademik  = gelarAkademik;
        this.bidangKeahlian = bidangKeahlian;
    }

    public String getNidn()           { return nidn; }
    public String getNamaLengkap()    { return namaLengkap; }
    public String getGelarAkademik()  { return gelarAkademik; }
    public String getBidangKeahlian() { return bidangKeahlian; }

    @Override
    public String toString() {
        return namaLengkap + ", " + gelarAkademik;
    }
}
