# Pertemuan 5 - Encapsulation with Class (Concept)

## Materi
Encapsulation with Class (Concept)

## Live Coding Project
**Sistem Pemesanan Tiket Bioskop**

Pada pertemuan ini konsep encapsulation diterapkan ke project Sistem Pemesanan Tiket Bioskop dengan membuat class `Film` yang menyimpan data film secara terlindungi.

## Implementasi Materi

Hal yang diterapkan (`Bioskopp.java`):

1. **Atribut private**

   Atribut `judul`, `harga`, dan `sisa` pada class `Film` dibuat `private` sehingga tidak bisa diakses langsung dari luar class.

2. **Constructor**

   Constructor `Film(judul, harga, sisa)` mengisi nilai awal saat objek dibuat.

3. **Getter**

   `getJudul()`, `getHarga()`, dan `getSisa()` dipakai untuk membaca nilai atribut.

4. **Setter**

   `setSisa()` mengubah jumlah kursi. Setter ini memvalidasi nilai agar sisa kursi tidak bisa menjadi minus.

5. **Method perhitungan di dalam class**

   `getTotal()` menghitung total harga (harga hari × jumlah tiket) di dalam class `Film`.

## Perubahan pada Program

Sebelumnya data film disimpan dalam variabel terpisah (`film1`, `harga1`, `sisa1`, dan seterusnya). Setelah dikembangkan, data tiap film dibungkus dalam sebuah objek `Film` dan seluruh film disimpan dalam array `Film[]`. Menu program juga dibuat berulang dengan `do-while` sampai pengguna memilih keluar, sehingga pengurangan sisa kursi dapat terlihat setelah pemesanan.
