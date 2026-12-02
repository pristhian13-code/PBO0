package pbo_java.project_individu;

public class Film {
    private String judul;
    private double harga;
    private int sisa;

    public Film(String judul, double harga, int sisa) {
        this.judul = judul;
        this.harga = harga;
        this.sisa = sisa;
    }

    public String getJudul() { return judul; }
    public double getHarga() { return harga; }
    public int getSisa() { return sisa; }

    public void setSisa(int sisa) {
        if (sisa >= 0) this.sisa = sisa;
    }

    public double getTotal(int hari, int jumlah) {
        return Tarif.hargahari(harga, hari) * jumlah;
    }
}
