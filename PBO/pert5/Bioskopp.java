package pbo_java.project_individu;

import java.util.Scanner;

class Film {
    private String judul;
    private double harga;
    private int sisa;

    Film(String judul, double harga, int sisa) {
        this.judul = judul;
        this.harga = harga;
        this.sisa = sisa;
    }
    public String getJudul() { return judul; }
    public double getHarga() { return harga; }
    public int getSisa() { return sisa; }
    public void setSisa(int sisa) { if (sisa >= 0) this.sisa = sisa; }

    public double getTotal(int hari, int jumlah) {
        return Bioskopp.hargahari(harga, hari) * jumlah;
    }
}

public class Bioskopp {
    static double hargahari(double harga, int kode) {
        return (kode == 0 || kode == 6) ? harga + 10000 : harga;
    }

    static double diskon(double total) {
        if (total > 250000) return total * 0.15;
        else if (total > 150000) return total * 0.05;
        else return 0;
    }

    static String namahari(int kode) {
        String[] h = {"Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        return h[kode];
    }

    public static void main(String[] args) {
        Scanner put = new Scanner(System.in);
        Film[] f = {new Film("Upin & Ipin Pulau Pulu-Pulu", 65000, 35),
                    new Film("Upin & Ipin Meet & Great With opet", 60000, 40)};
        int menu;

        do {
            System.out.println("\n   Selamat Datang di CIGIVAI    ");
            System.out.println("1. Film Yang Sedang Ditayangkan");
            System.out.println("2. Pemesanan Tiket Film");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu : ");
            menu = put.nextInt();

            switch (menu) {
                case 1:
                    for (int i = 0; i < f.length; i++)
                        System.out.println((i + 1) + ". " + f[i].getJudul() + " | Rp " + f[i].getHarga() + " | Sisa " + f[i].getSisa());
                    break;
                case 2:
                    System.out.print("Film (1/2) : ");
                    int p = put.nextInt() - 1;
                    System.out.print("Nama : ");
                    String nama = put.next();
                    System.out.print("Hari (0=Minggu - 6=Sabtu) : ");
                    int hari = put.nextInt();
                    System.out.print("Jumlah Tiket : ");
                    int jml = put.nextInt();
                    if (p < 0 || p > 1 || hari < 0 || hari > 6) {
                        System.out.println("Input tidak valid!");
                        break;
                    }
                    if (jml > f[p].getSisa()) {
                        System.out.println("Kursi penuh. Sisa: " + f[p].getSisa());
                        break;
                    }
                    double total = f[p].getTotal(hari, jml);
                    f[p].setSisa(f[p].getSisa() - jml);
                    System.out.println("   Resi Tiket Bioskop   ");
                    System.out.println("Nama   : " + nama);
                    System.out.println("Film   : " + f[p].getJudul());
                    System.out.println("Hari   : " + namahari(hari));
                    System.out.println("Jumlah : " + jml + " Tiket");
                    System.out.printf("Total  : Rp %.0f%n", total);
                    System.out.printf("Diskon : Rp %.0f%n", diskon(total));
                    System.out.printf("Bayar  : Rp %.0f%n", total - diskon(total));
                    break;
                case 3:
                    System.out.println("Terimakasih");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (menu != 3);
    }
}
