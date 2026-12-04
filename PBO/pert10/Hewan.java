package pert10;

public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getnama() {
        return nama;
    }

    public void bergerak() {
        System.out.println(nama + " bergerak di laut.");
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public void bernapas() {
        System.out.println(nama + " sedang bernapas.");
    }
}
