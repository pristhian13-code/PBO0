package pert8;

// MULTILEVEL: Karyawan -> Divisi -> Senior
class Karyawan {
    protected String nama;
    protected double gaji;

    Karyawan(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    void tampilData() {
        System.out.println("Nama : " + nama);
        System.out.println("Gaji : Rp " + gaji);
    }
}

class Divisi extends Karyawan {
    protected String divisi;

    Divisi(String nama, double gaji, String divisi) {
        super(nama, gaji);
        this.divisi = divisi;
    }

    void tampilDivisi() {
        System.out.println("Divisi : " + divisi);
    }
}

class Senior extends Divisi {
    private int masaKerja;

    Senior(String nama, double gaji, String divisi, int masaKerja) {
        super(nama, gaji, divisi);
        this.masaKerja = masaKerja;
    }

    void tampilMasaKerja() {
        System.out.println("Masa kerja : " + masaKerja + " tahun");
    }
}

public class QuizKaryawan {
    public static void main(String[] args) {
        Senior s = new Senior("Budi", 8000000, "Keuangan", 6);
        s.tampilData();      
        s.tampilDivisi();    
        s.tampilMasaKerja(); 
    }
}
