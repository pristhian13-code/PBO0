# Pertemuan 9 - Inheritance

## Materi
Inheritance (Basic & Detail)

## Live Coding Project
**Sistem Pemesanan Tiket Bioskop**

Pada pertemuan ini project dikembangkan dengan inheritance, yaitu menurunkan class film menjadi beberapa jenis film agar fitur class induk dapat dipakai ulang.

## Implementasi Materi

Inheritance yang dipakai adalah **Multilevel Inheritance** dengan rantai `Film → Premium → IMAX`.

Bagian yang diterapkan:

1. **Superclass**

   `Film` menjadi class induk yang berisi data film, `getTotal()`, dan `getKategori()`.

2. **Subclass**

   `Premium` mewarisi `Film` dan menambahkan biaya tambahan per tiket. `IMAX` mewarisi `Premium` dan menambahkan ukuran layar.

3. **Overriding**

   `getTotal()` dan `getKategori()` ditimpa pada `Premium`, sedangkan `getKategori()` ditimpa lagi pada `IMAX`.

4. **Polymorphism**

   Array bertipe `Film[]` berisi objek `Film`, `Premium`, dan `IMAX`. Pemanggilan `getTotal()` dan `getKategori()` otomatis memakai versi sesuai jenis objeknya.

5. **Tanpa `super`**

   Constructor subclass mengisi data induk lewat setter, dan class induk menyediakan constructor kosong. Pemanggilan `super(...)` tidak dipakai.

## Perubahan pada Program

Sebelumnya semua film diperlakukan sama. Setelah dikembangkan, film dibedakan menjadi reguler, premium, dan IMAX. Harga total dan kategori ditentukan oleh class masing-masing, sehingga `Bioskop` cukup memanggil method yang sama untuk semua jenis film.
