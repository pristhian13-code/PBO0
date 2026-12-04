# Pertemuan 10 - Polymorphism (Java)

Materi **Polymorphism** dalam Pemrograman Berorientasi Objek (OOP) dengan contoh bertema **hewan laut**, dari class induk sampai class anak.

## Apa itu Polymorphism?

Polymorphism berasal dari bahasa Yunani: *poly* (banyak) dan *morph* (bentuk). Dalam OOP, artinya **satu perintah yang sama dapat menghasilkan perilaku yang berbeda tergantung objek yang menjalankannya**.

Contoh: perintah `bergerak()` pada Orca berarti berenang cepat dan melompat, sedangkan pada Gurita berarti bergerak dengan 8 tentakel.

## Konsep yang Dipakai

| Konsep | Penjelasan |
|---|---|
| **Inheritance (pewarisan)** | Class anak mewarisi atribut dan method dari class induk memakai kata kunci `extends`. |
| **Method Overriding** | Class anak menulis ulang method milik induk dengan isi yang berbeda. |
| **`@Override`** | Anotasi penanda bahwa sebuah method menggantikan method induk. Compiler akan error jika nama method tidak cocok, sehingga terhindar dari salah ketik. |
| **Upcasting** | Objek anak disimpan dalam variabel bertipe induk, contoh `Hewan h = new Orca("Orca");`. |
| **Dynamic Method Dispatch** | Java memilih method yang dijalankan berdasarkan **tipe objek aslinya** saat program berjalan, bukan tipe variabelnya. |

### Aturan Override

- Nama method, parameter, dan tipe kembalian harus sama dengan method di induk.
- Hak akses tidak boleh lebih sempit dari induk (induk `public`, anak juga harus `public`).

## Struktur Class

```
Hewan                (induk)
├── Orca
├── Megalodon
└── Gurita
```

Setiap hewan memiliki 3 ciri makhluk hidup yang diwujudkan sebagai method:

| Method | Keterangan |
|---|---|
| `bergerak()` | Cara hewan berpindah tempat |
| `makan()` | Makanan hewan |
| `bernapas()` | Cara hewan bernapas |

## Struktur File

```
pert10/
├── Hewan.java       # Class induk
├── Orca.java        # Class anak
├── Megalodon.java   # Class anak
├── Gurita.java      # Class anak
├── Main.java        # Demo polymorphism
└── README.md
```

## Cuplikan Kode

**Class induk** (`Hewan.java`)

```java
package pert10;

public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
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
```

**Class anak** (`Orca.java`)

```java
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
```

**Demo polymorphism** (`Main.java`)

```java
package pert10;

public class Main {
    public static void main(String[] args) {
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
```

## Contoh Output

```
Orca berenang cepat dan melompat di atas air.
Orca memangsa ikan, anjing laut, dan singa laut.
Orca bernapas dengan paru-paru lewat lubang di kepalanya.

Megalodon berenang menggerakkan ekornya yang raksasa dengan kuat.
Megalodon memangsa paus dan ikan besar.
Megalodon bernapas dengan insang.

Gurita bergerak dengan 8 tentakel dan menyemprotkan air.
Gurita makan kepiting dan kerang.
Gurita bernapas dengan insang di dalam rongga mantelnya.
```

Perhatikan bahwa `hewan.bergerak()` ditulis satu kali di dalam perulangan, tetapi hasilnya berbeda untuk tiap objek. Itulah polymorphism.

## Cara Menjalankan

Dari folder di atas `pert10`:

```bash
javac pert10/*.java
java pert10.Main
```

Atau jalankan `Main.java` langsung lewat tombol **Run** di VS Code (butuh Extension Pack for Java).

## Manfaat Polymorphism

- Kode lebih ringkas, tidak perlu `if-else` untuk tiap jenis hewan.
- Mudah dikembangkan: untuk menambah hewan baru (misalnya `Penyu`), cukup buat class anak baru tanpa mengubah kode lama.
- Kode lebih rapi dan mudah dipelihara.