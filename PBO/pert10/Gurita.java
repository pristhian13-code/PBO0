package pert10;

public class Gurita extends Hewan {

    public Gurita(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan 8 tentakel dan menyemprotkan air.");
    }

    @Override
    public void makan() {
        System.out.println(nama + " makan kepiting dan kerang.");
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas dengan insang di dalam rongga mantelnya.");
    }
}