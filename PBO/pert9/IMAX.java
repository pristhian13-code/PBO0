package pbo_java.project_individu;

// MULTILEVEL
public class IMAX extends Premium {
    private int ukuranLayar; // dalam meter

    public IMAX(String judul, double harga, int sisa, double biayaTambahan, int ukuranLayar) {
        setJudul(judul);
        setHarga(harga);
        setSisa(sisa);
        setBiayaTambahan(biayaTambahan);
        this.ukuranLayar = ukuranLayar;
    }

    @Override
    public String getKategori() {
        return "Film IMAX (layar " + ukuranLayar + " m)";
    }
}
