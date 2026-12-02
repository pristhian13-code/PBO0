package pbo_java.project_individu;

import java.util.Scanner;

public class Bioskopp{
    static double hargahari (double harga,int kodehari){
        if(kodehari == 0 || kodehari == 6){
            return harga + 10000;
        }else{
            return harga;
        }
    }

    static double diskon(double total){
        double persen;
        if(total > 250000){
            persen = 0.15;
        }else if(total > 150000){
            persen = 0.05;
        }else {
            persen = 0;
        }
        return total * persen;
    }

    static String namahari(int kode){
        if(kode == 0){
            return ("Minggu");
        }else  if(kode == 1){
            return ("Senin");
        }else if(kode == 2){
            return ("Selasa");
        }else if(kode == 3){
            return ("Rabu");
        }else if(kode == 4){
            return ("Kamis");
        }else if(kode == 5){
            return ("Jumat");
        }else if(kode == 6){
            return ("Sabtu");
        }else{
            return ("Kode yang anda pilih tidak ada, Pilih kode 0-6!");
        }
    }

    public static void main(String[] args) {
        Scanner put = new Scanner(System.in);

        String film1 = "Upin & Ipin Pulau Pulu-Pulu";
        double harga1 = 65000;
        int sisa1 = 35; 

        String film2 = "Upin & Ipin Meet & Great With opet";
        double harga2 = 60000;
        int sisa2 = 40;
        
        System.out.println("   Selamat Datang di CIGIVAI    ");
        System.out.println("================================");
        System.out.println("1. Film Yang Sedang Diatayangkan");
        System.out.println("2. Pemesanan Tiket Film");
        System.out.println("3. Keluar Program Bioskop");
        System.out.print("Pilihlah Menu Anda : ");
        int menu = put.nextInt();

        switch (menu) { 
            case 1 :
                System.out.println("Film yang tayang perdana");
                System.out.println("1. " + film1);
                System.out.println("2. Harga : " + harga1);
                System.out.println("3. Sisa Kursi : " + sisa1);
                System.out.println("1. " + film2);
                System.out.println("2. Harga : " + harga2);
                System.out.println("3. Sisa Kursi : " + sisa2);
                break;

            case 2:
                System.out.println("Pilih Film yang anda inginkan");
                System.out.println("=============================");
                System.out.println("1. " + film1);
                System.out.println("2. " + film2 );
                System.out.print("Pilih film anda: ");
                int pilih = put.nextInt();

                System.out.print("Nama Pelanggan : ");
                String nama = put.next();
                System.out.print("Hari (Pilih dari 0=Minggu sampai 6=Sabtu): ");
                int hari = put.nextInt();
                if (hari < 0 || hari > 6){
                    System.out.println("Pilihan harimu salah, Pilihlah 0 - 6 kodenya ");
                    break;
                }
                 
                System.out.print("Jumlah Tiket: ");
                int jumlah = put.nextInt();

                String film;
                double harga;
                int sisa;
                if (pilih == 1) {
                    film = film1;
                    harga = harga1;
                    sisa = sisa1;
                }else if(pilih == 2) {
                    film = film2;
                    harga = harga2;
                    sisa = sisa2;
                }else{
                    System.out.print("Pilihanmu tidak valid, pilihlah film 1 atau 2 ");                   
                    break;
                }

                if (jumlah > sisa) {
                    System.out.println("Maaf, kursi sudah penuh. Sisa: " + sisa);
                } else {
                    double hhHari = hargahari(harga, hari);
                    double total = hhHari * jumlah;
                    double diskon = diskon(total);
                    double bayar = total - diskon;
                System.out.println("   Resi Tiket Bioskop anda   ");
                System.out.println("=============================");
                System.out.println("1.Nama    : " + nama);
                System.out.println("2.Film    : " + film);
                System.out.println("3.Hari    : " + namahari(hari));
                System.out.println("4.Jumlah  : " + jumlah + " Tiket");
                System.out.printf("5.Total   : Rp %.0f%n", total);
                System.out.printf("6.Diskon  : Rp %.0f%n", diskon);
                System.out.printf("7.Bayar   : Rp %.0f%n", bayar);
                }
                break;

            case 3 :
                System.out.println("Anda Keluar Program Bioskop, Terimakasih");
                break;

            default :
                System.out.println("Pilihanmu tidak valid");
        }
        put.close();
    }
}