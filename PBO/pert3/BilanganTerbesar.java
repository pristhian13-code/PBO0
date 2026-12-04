package pert3;

import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Bilangan pertama : ");
        int blg1 = in.nextInt();
        System.out.print("Bilangan kedua   : ");
        int blg2 = in.nextInt();

        if (blg1 > blg2) {
            System.out.println("Bilangan terbesar : " + blg1);
        } else if (blg2 > blg1) {
            System.out.println("Bilangan terbesar : " + blg2);
        } else {
            System.out.println("Kedua bilangan sama besar");
        }
        in.close();
    }
}
