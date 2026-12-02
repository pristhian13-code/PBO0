package pbo_java.project_individu;

public class Film {
    private String judul;
    private double harga;
    private int sisa;

    private static int jumlahFilm = 0;

    public Film() {
        jumlahFilm++;
    }

    public Film(String judul, double harga, int sisa) {
        this.judul = judul;
        this.harga = harga;
        this.sisa = sisa;
        jumlahFilm++;
    }

    public static int getJumlahFilm() { return jumlahFilm; }

    public String getJudul() { return judul; }
    public double getHarga() { return harga; }
    public int getSisa() { return sisa; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setHarga(double harga) { if (harga >= 0) this.harga = harga; }
    public void setSisa(int sisa) { if (sisa >= 0) this.sisa = sisa; }

    public double getTotal(int hari, int jumlah) {
        return Tarif.hargahari(harga, hari) * jumlah;
    }

    public String getKategori() {
        return "Film Reguler";
    }
}
