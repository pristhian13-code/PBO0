package pbo_java.project_individu;

public class Tarif {
    public static double hargahari(double harga, int kode) {
        return (kode == 0 || kode == 6) ? harga + 10000 : harga;
    }

    public static double diskon(double total) {
        if (total > 250000) return total * 0.15;
        else if (total > 150000) return total * 0.05;
        else return 0;
    }
}
