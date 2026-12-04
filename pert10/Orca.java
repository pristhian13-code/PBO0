package pert10;

public class Orca extends Hewan {

    public Orca(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " berenang cepat dan melompat di atas air.");
    }

    @Override
    public void makan() {
        System.out.println(nama + " memangsa ikan, anjing laut, dan singa laut.");
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas dengan paru-paru lewat lubang di kepalanya.");
    }
}