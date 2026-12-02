# Pertemuan 7 - Memory Management

## Materi
Memory Management

## Live Coding Project
**Sistem Pemesanan Tiket Bioskop**

Pada pertemuan ini project dikembangkan dengan menerapkan konsep memory management, yaitu cara Java mengatur memori pada call stack dan heap.

## Implementasi Materi

Bagian yang diterapkan:

1. **Variabel dan Method Static**

   Variabel `jumlahFilm` pada class `Film` bersifat `static` sehingga dipakai bersama oleh semua objek. Method `getJumlahFilm()` dipanggil langsung lewat nama class.

2. **Call Frame - Variabel Sederhana**

   Method `kurangiKursi(int kursi, int jml)` menerima salinan nilai. Perubahan di dalam method tidak memengaruhi nilai aslinya karena frame method dihapus saat method selesai.

3. **Call Frame - Variabel Referensi**

   Method `kurangiSisa(Film film, int jml)` menerima alamat objek di heap, sehingga objek aslinya ikut berubah.

4. **Typical Calling Sequence**

   Saat pemesanan, urutan pemanggilannya `main` → `getTotal` → `hargahari`. Setiap method membuat call frame baru di call stack lalu dilepas ketika selesai.

5. **Heap dan Garbage Collection**

   Objek `Film` dibuat dengan `new` di heap, sedangkan referensi `f` berada di call stack. Di akhir program `f = null` membuat objek tidak lagi memiliki referensi sehingga menjadi sasaran garbage collector.

## Perubahan pada Program

Program ditambah variabel static untuk menghitung jumlah film, dua method untuk membandingkan variabel sederhana dan variabel referensi, serta penutup program yang mendemonstrasikan keduanya. Saat memilih menu Keluar, hasil perbandingan ditampilkan: nilai variabel sederhana tidak berubah, sedangkan sisa kursi pada objek film berubah.
