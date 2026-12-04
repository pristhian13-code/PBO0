package pert10;

public class Main {
    public static void main(String[] args) {
        // Polymorphism: referensi bertipe induk (Hewan), objek bertipe anak
        Hewan h1 = new Orca("Orca");
        Hewan h2 = new Megalodon("Megalodon");
        Hewan h3 = new Gurita("Gurita");

        Hewan[] hewanLaut = {h1, h2, h3};

        for (Hewan hewan : hewanLaut) {
            hewan.bergerak();
            hewan.makan();
            hewan.bernapas();
            System.out.println();
        }
    }
}