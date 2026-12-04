package pert3;

import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Total pembelian : ");
        double pembelian = in.nextDouble();

        double persen;
        if (pembelian >= 500000) {
            persen = 0.20;
        } else if (pembelian >= 200000) {
            persen = 0.10;
        } else {
            persen = 0;
        }

        double diskon = pembelian * persen;
        double bayar = pembelian - diskon;
        System.out.println("Diskon      : Rp " + diskon);
        System.out.println("Total bayar : Rp " + bayar);
        in.close();
    }
}
