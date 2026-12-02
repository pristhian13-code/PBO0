package pbo_java.project_individu;

public class Premium extends Film {
    private double biayaTambahan;

    public Premium() {
    }

    public Premium(String judul, double harga, int sisa, double biayaTambahan) {
        setJudul(judul);
        setHarga(harga);
        setSisa(sisa);
        setBiayaTambahan(biayaTambahan);
    }

    public double getBiayaTambahan() { return biayaTambahan; }
    public void setBiayaTambahan(double biayaTambahan) { this.biayaTambahan = biayaTambahan; }

    @Override
    public double getTotal(int hari, int jumlah) {
        return (Tarif.hargahari(getHarga(), hari) + biayaTambahan) * jumlah;
    }

    @Override
    public String getKategori() {
        return "Film Premium";
    }
}
