# Pertemuan 6 - Encapsulation

## Materi
Encapsulation

## Live Coding Project
**Sistem Pemesanan Tiket Bioskop**

Pada pertemuan ini project dipecah ke beberapa class dan file, dengan encapsulation tetap dipakai untuk mengatur akses data.

## Implementasi Materi

Bagian yang diterapkan:

1. **Private Attribute**

   Atribut `judul`, `harga`, dan `sisa` pada class `Film` berstatus `private`.

2. **Constructor**

   Constructor pada class `Film` memberi nilai awal atribut ketika objek dibuat.

3. **Getter**

   `getJudul()`, `getHarga()`, dan `getSisa()` mengambil nilai atribut yang private.

4. **Setter**

   `setSisa()` mengubah jumlah kursi lewat method, dengan validasi nilai tidak boleh minus.

5. **Pembagian class**

   Program dibagi menjadi empat file, yaitu `Film` (data dan perhitungan total), `Tarif` (harga hari dan diskon), `Hari` (nama hari), dan `Bioskop` (menu utama).

## Perubahan pada Program

Sebelumnya semua bagian program berada dalam satu file. Setelah dikembangkan, setiap class memiliki tugasnya sendiri: `Film` menjaga datanya lewat getter dan setter, `Tarif` dan `Hari` berisi method static, sedangkan `Bioskop` hanya mengatur alur menu dan memanggil class lainnya.
