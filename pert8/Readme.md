# Pertemuan 8 - Quiz Inheritance

## Materi
Inheritance (Basic)

## Live Coding Quiz
**Quiz Inheritance**

Live coding pertemuan ini mengerjakan soal quiz dari slide materi Inheritance dengan bahasa Java.

## Implementasi Materi

Quiz berfokus pada pewarisan class. Tiga latihan yang dikerjakan:

1. **Quiz 1 - Karyawan (Multilevel Inheritance)** (`QuizKaryawan.java`)

   Pewarisan dibuat bertingkat. `Karyawan` adalah superclass dengan atribut nama dan gaji serta method `tampilData()`. `Divisi` mewarisi `Karyawan`, lalu `Senior` mewarisi `Divisi`.

   Karena itu objek `Senior` dapat memakai method dari ketiga class.

2. **Quiz 2 - Buah (Hierarchical Inheritance)** (`QuizBuah.java`)

   Satu superclass diwarisi oleh beberapa subclass. `Buah` adalah superclass dengan atribut nama dan method `tampilkan()`.

   `Mangga` dan `Jeruk` adalah subclass yang mewarisi `Buah`. Masing-masing memiliki atribut harga dan stok serta method untuk menampilkan detailnya.

3. **Quiz 3 - Orang (Hierarchical Inheritance)** (`QuizOrang.java`)

   `Orang` adalah superclass dengan atribut nama dan umur serta method `tampilkanData()`.

   `Pelatih` dan `Anggota` adalah subclass yang mewarisi `Orang`. Pelatih menambahkan jadwal melatih, sedangkan Anggota menambahkan level kursus.
