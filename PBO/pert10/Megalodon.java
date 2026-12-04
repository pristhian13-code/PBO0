package pert10;

public class Megalodon extends Hewan {

    public Megalodon(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " berenang menggerakkan ekornya yang raksasa dengan kuat.");
    }

    @Override
    public void makan() {
        System.out.println(nama + " memangsa paus dan ikan besar.");
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas dengan insang.");
    }
}