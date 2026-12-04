package pert8;

// HIERARCHICAL: Orang -> Pelatih dan Orang -> Anggota
class Orang {
    protected String nama;
    protected int umur;

    Orang(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilkanData() {
        System.out.println("Nama : " + nama + " | Umur : " + umur);
    }
}

class Pelatih extends Orang {
    private String jadwal;

    Pelatih(String nama, int umur, String jadwal) {
        super(nama, umur);
        this.jadwal = jadwal;
    }

    void tampilkanJadwal() {
        tampilkanData();
        System.out.println("Jadwal melatih : " + jadwal);
    }
}

class Anggota extends Orang {
    private String levelKursus;

    Anggota(String nama, int umur, String levelKursus) {
        super(nama, umur);
        this.levelKursus = levelKursus;
    }

    void tampilkanLevel() {
        tampilkanData();
        System.out.println("Level kursus : " + levelKursus);
    }
}

public class QuizOrang {
    public static void main(String[] args) {
        Pelatih p = new Pelatih("Rina", 30, "Senin dan Kamis, 16.00");
        Anggota a = new Anggota("Dimas", 17, "Pemula");
        p.tampilkanJadwal();
        a.tampilkanLevel();
    }
}
