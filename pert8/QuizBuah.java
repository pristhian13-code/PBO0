package pert8;

// HIERARCHICAL: Buah -> Mangga dan Buah -> Jeruk
class Buah {
    protected String nama;

    Buah(String nama) {
        this.nama = nama;
    }

    void tampilkan() {
        System.out.println("Buah : " + nama);
    }
}

class Mangga extends Buah {
    private double harga;
    private int stok;

    Mangga(String nama, double harga, int stok) {
        super(nama);
        this.harga = harga;
        this.stok = stok;
    }

    void tampilDetail() {
        tampilkan();
        System.out.println("Harga : Rp " + harga + " | Stok : " + stok);
    }
}

class Jeruk extends Buah {
    private double harga;
    private int stok;

    Jeruk(String nama, double harga, int stok) {
        super(nama);
        this.harga = harga;
        this.stok = stok;
    }

    void tampilDetail() {
        tampilkan();
        System.out.println("Harga : Rp " + harga + " | Stok : " + stok);
    }
}

public class QuizBuah {
    public static void main(String[] args) {
        Mangga m = new Mangga("Mangga Harum Manis", 25000, 40);
        Jeruk j = new Jeruk("Jeruk Medan", 18000, 60);
        m.tampilDetail();
        j.tampilDetail();
    }
}
