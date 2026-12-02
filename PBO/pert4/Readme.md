# Pertemuan 4 - Function and Parameter

## Materi
Function and Parameter

## Live Coding Project
**Sistem Pemesanan Tiket Bioskop**

Pada pertemuan ini project Sistem Pemesanan Tiket Bioskop (CIGIVAI) dikembangkan dengan memakai materi method yang memiliki parameter dan nilai kembalian.

## Implementasi Materi

Tiga method dibuat di dalam program (`Bioskopp.java`):

1. **`hargahari(harga, kodehari)`**

   Menerima harga tiket dan kode hari, lalu mengembalikan harga akhir. Pada Sabtu dan Minggu harga naik Rp 10.000.

2. **`diskon(total)`**

   Menerima total harga dan mengembalikan nominal diskon, yaitu 15% jika total di atas Rp 250.000 dan 5% jika di atas Rp 150.000.

3. **`namahari(kode)`**

   Menerima kode hari (0-6) dan mengembalikan nama harinya dalam bentuk `String`.

## Perubahan pada Program

Program sudah memakai tipe data, variabel, ekspresi, dan control statement dari pertemuan sebelumnya. `String` dan `double` menyimpan judul serta harga film, `Scanner` membaca input, `switch` mengatur menu, dan `if-else` memvalidasi pilihan film dan hari.

Pada pertemuan ini perhitungan harga hari, diskon, dan penulisan nama hari dipindahkan ke method masing-masing yang menerima parameter dan mengembalikan nilai dengan `return`. Dengan begitu `main` cukup memanggil method tersebut, sehingga kode lebih rapi dan method dapat dipakai ulang untuk kedua film.
