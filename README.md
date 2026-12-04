## LingoSpace – Aplikasi Penerjemah Multibahasa

Anggota Kelompok:

1. Nur Hatifah Hasanah (202510370110189)
2. Intan Retno Anjani (202510370110176)

## 1. Deskripsi Aplikasi

LingoSpace merupakan aplikasi desktop penerjemah multibahasa yang dikembangkan menggunakan bahasa pemrograman Java dengan library Java Swing.

Aplikasi ini dirancang untuk membantu pengguna menerjemahkan teks dari satu bahasa ke bahasa lainnya dengan mudah. Pengguna dapat memilih bahasa asal, bahasa tujuan, memasukkan teks, dan melihat hasil terjemahan melalui antarmuka aplikasi.

LingoSpace menggunakan MyMemory Translation API sebagai layanan penerjemah online sehingga membutuhkan koneksi internet untuk menjalankan proses penerjemahan.

## 2. Tujuan Pembuatan

Tujuan pembuatan aplikasi LingoSpace adalah:

- Mempermudah pengguna dalam menerjemahkan teks ke berbagai bahasa.
- Menyediakan pilihan bahasa asal dan bahasa tujuan.
- Menyediakan fitur penyimpanan riwayat penerjemahan.
- Memungkinkan pengguna menyimpan hasil terjemahan sebagai favorit.
- Menerapkan konsep pemrograman Java dan pembuatan antarmuka menggunakan Java Swing.
- Menerapkan penggunaan API, pengolahan data JSON, serta penyimpanan data menggunakan file.

## 3. Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama untuk mengembangkan aplikasi. |
| Java Swing | Membuat tampilan antarmuka aplikasi desktop. |
| Java AWT | Mendukung komponen dan pengaturan tampilan aplikasi. |
| IntelliJ IDEA | IDE untuk menulis, mengelola, dan menjalankan program. |
| MyMemory Translation API | Layanan online untuk menerjemahkan teks. |
| Java HttpClient | Mengirim permintaan HTTP ke layanan penerjemah. |
| JSON | Format data respons dari layanan API. |
| Java NIO File I/O | Membaca dan menyimpan data riwayat serta favorit. |

## 4. Penjelasan Fitur Aplikasi

### A. Beranda

Beranda merupakan halaman utama yang ditampilkan ketika aplikasi pertama kali dibuka.

**Fungsi:**
- Menampilkan nama dan informasi singkat aplikasi.
- Memberikan akses menuju fitur penerjemahan.
- Menjadi halaman awal navigasi aplikasi.

**Cara kerja:**
1. Pengguna membuka aplikasi LingoSpace.
2. Sistem menampilkan halaman Beranda.
3. Pengguna menekan tombol Mulai Terjemahkan.
4. Sistem berpindah ke halaman Terjemahkan.

### B. Terjemahkan

Terjemahkan merupakan fitur utama yang digunakan untuk mengubah teks dari satu bahasa ke bahasa lainnya.

**Fungsi:**
- Menerjemahkan teks berdasarkan bahasa yang dipilih.
- Menampilkan hasil terjemahan secara langsung melalui aplikasi.

**Cara kerja:**
1. Pengguna memilih bahasa asal.
2. Pengguna memilih bahasa tujuan.
3. Pengguna memasukkan teks pada kolom input.
4. Pengguna menekan tombol Terjemahkan.
5. Program mengirimkan teks dan kode bahasa ke MyMemory Translation API.
6. Server memproses permintaan dan mengirimkan respons dalam format JSON.
7. Program membaca hasil terjemahan dan menampilkannya pada kolom hasil.

### C. Tukar Bahasa

Fitur ini digunakan untuk menukar posisi bahasa asal dan bahasa tujuan.

**Cara kerja:**
1. Pengguna memilih bahasa asal dan bahasa tujuan.
2. Pengguna menekan tombol Tukar Bahasa.
3. Program mengambil pilihan bahasa yang sedang digunakan.
4. Program menukar posisi kedua bahasa tersebut.

**Fungsi:** Mempermudah pengguna ketika ingin menerjemahkan teks ke arah sebaliknya.

### D. Hapus

Fitur ini digunakan untuk mengosongkan teks masukan dan hasil terjemahan.

**Cara kerja:**
1. Pengguna menekan tombol Hapus.
2. Program menghapus isi kolom teks masukan.
3. Program menghapus hasil terjemahan.
4. Pengguna dapat memasukkan teks baru.

### E. Salin Hasil

Fitur ini digunakan untuk menyalin hasil terjemahan ke clipboard komputer.

**Cara kerja:**
1. Pengguna melakukan penerjemahan.
2. Pengguna menekan tombol Salin Hasil.
3. Program mengambil teks dari kolom hasil terjemahan.
4. Teks disalin ke clipboard.
5. Pengguna dapat menempelkan teks ke aplikasi lain menggunakan perintah Paste atau Ctrl + V.

### F. Simpan Favorit

Fitur ini digunakan untuk menyimpan hasil terjemahan yang dianggap penting oleh pengguna.

**Cara kerja:**
1. Pengguna memasukkan teks yang ingin diterjemahkan.
2. Pengguna melakukan penerjemahan.
3. Pengguna menekan tombol Simpan Favorit.
4. Program menyimpan informasi bahasa, teks asli, dan hasil terjemahan ke file favorit.txt.
5. Data dapat dilihat kembali melalui menu Favorit.

### G. Riwayat

Fitur Riwayat digunakan untuk menyimpan dan menampilkan daftar teks yang pernah berhasil diterjemahkan.

**Cara kerja:**
1. Pengguna melakukan penerjemahan hingga berhasil.
2. Program secara otomatis menyimpan data penerjemahan.
3. Data mencakup bahasa asal, bahasa tujuan, teks asli, dan hasil terjemahan.
4. Data disimpan dalam file riwayat.txt.
5. Pengguna membuka menu Riwayat untuk melihat data yang tersimpan.

### H. Panduan

Fitur Panduan menyediakan informasi mengenai cara menggunakan aplikasi dan fungsi setiap fitur.

**Cara kerja:**
1. Pengguna membuka menu Panduan.
2. Sistem menampilkan informasi penggunaan aplikasi.
3. Pengguna dapat membaca petunjuk untuk menggunakan fitur-fitur LingoSpace.

## 5. Penjelasan Cara Kerja Sistem

Secara umum, proses kerja LingoSpace dimulai ketika pengguna membuka aplikasi dan memilih bahasa asal serta bahasa tujuan.

Setelah pengguna memasukkan teks dan menekan tombol Terjemahkan, program menggunakan Java HttpClient untuk mengirimkan permintaan ke MyMemory Translation API. Permintaan tersebut berisi teks yang akan diterjemahkan beserta pasangan kode bahasa.

MyMemory Translation API kemudian memproses permintaan dan mengirimkan respons dalam format JSON. Program membaca bagian hasil terjemahan (`translatedText`), memproses karakter khusus agar dapat ditampilkan dengan benar, kemudian menampilkan hasilnya pada antarmuka aplikasi.

Proses komunikasi dengan API dijalankan menggunakan SwingWorker agar proses penerjemahan tidak menghambat respons antarmuka pengguna.

Setelah penerjemahan berhasil, program menyimpan data secara otomatis ke file riwayat. Pengguna juga dapat menyimpan hasil terjemahan tertentu secara manual ke daftar favorit.

## 6. Struktur Program

Struktur utama project LingoSpace adalah sebagai berikut:

```text
LingoSpace/
│
├── src/
│   └── LingoSpace.java
│
├── screenshots/
│   ├── beranda.png
│   ├── terjemahkan.png
│   ├── riwayat.png
│   ├── favorit.png
│   └── panduan.png
│
└── README.md
```

File penyimpanan data dibuat secara otomatis pada direktori pengguna komputer:

```text
.lingospace/
├── riwayat.txt
└── favorit.txt
```

Keterangan:
- `LingoSpace.java` merupakan file utama yang berisi kode program aplikasi.
- `screenshots/` merupakan folder untuk menyimpan dokumentasi tampilan aplikasi.
- `README.md` merupakan file dokumentasi project.
- `riwayat.txt` digunakan untuk menyimpan data penerjemahan secara otomatis.
- `favorit.txt` digunakan untuk menyimpan hasil terjemahan yang dipilih pengguna.

## 7. Cara Menjalankan Aplikasi

Berikut langkah-langkah untuk menjalankan LingoSpace:

1. Pastikan Java Development Kit (JDK) sudah terpasang pada komputer.
2. Buka IntelliJ IDEA.
3. Buka project LingoSpace.
4. Pastikan konfigurasi JDK sudah dipilih dengan benar.
5. Buka file `LingoSpace.java`.
6. Klik tombol Run.
7. Tunggu hingga jendela aplikasi LingoSpace muncul.
8. Pastikan komputer terhubung ke internet agar fitur penerjemahan dapat digunakan.

## 8. Cara Menggunakan Aplikasi

Berikut langkah-langkah penggunaan aplikasi LingoSpace:

### 1. Membuka Aplikasi
Jalankan aplikasi melalui IntelliJ IDEA. Setelah berhasil dibuka, pengguna akan diarahkan ke halaman Beranda.

### 2. Memulai Penerjemahan
Pada halaman Beranda, tekan tombol Mulai Terjemahkan untuk membuka halaman penerjemah.

### 3. Memilih Bahasa
Pilih bahasa asal dan bahasa tujuan sesuai kebutuhan melalui pilihan bahasa yang tersedia.

### 4. Memasukkan Teks
Masukkan teks yang ingin diterjemahkan pada kolom input.

### 5. Melakukan Penerjemahan
Tekan tombol Terjemahkan dan tunggu hingga hasil penerjemahan muncul pada kolom hasil.

### 6. Menggunakan Fitur Tambahan
Setelah hasil terjemahan muncul, pengguna dapat menggunakan beberapa fitur tambahan:
- Tukar Bahasa untuk menukar posisi bahasa asal dan tujuan.
- Hapus untuk mengosongkan teks masukan dan hasil terjemahan.
- Salin Hasil untuk menyalin teks hasil terjemahan ke clipboard.
- Simpan Favorit untuk menyimpan hasil terjemahan yang ingin digunakan kembali.

### 7. Melihat Riwayat dan Favorit
Pengguna dapat membuka menu Riwayat untuk melihat hasil penerjemahan sebelumnya dan menu Favorit untuk melihat hasil terjemahan yang telah disimpan secara manual.

### 8. Membuka Panduan
Pengguna dapat membuka menu Panduan untuk mengetahui petunjuk penggunaan dan fungsi fitur yang tersedia pada aplikasi.

**Catatan:** LingoSpace membutuhkan koneksi internet untuk melakukan penerjemahan melalui MyMemory Translation API. Panjang teks masukan dibatasi hingga 450 byte UTF-8.

## 9. Dokumentasi Screenshot

Berikut merupakan dokumentasi tampilan aplikasi LingoSpace pada setiap halaman.

### A. Halaman Beranda

Halaman utama yang menampilkan informasi singkat mengenai aplikasi dan akses menuju fitur penerjemahan.

![Halaman Beranda](C:\Users\INTAN\OneDrive\Pictures\Screenshots 1\Screenshot 2026-12-04 142006.png)

### B. Halaman Terjemahkan

Halaman utama penerjemahan yang menampilkan pilihan bahasa asal, bahasa tujuan, kolom teks masukan, dan hasil terjemahan.

![Halaman Terjemahkan](C:\Users\INTAN\OneDrive\Pictures\Screenshots 1\Screenshot 2026-12-04 142354.png)

### C. Halaman Riwayat

Halaman yang menampilkan daftar penerjemahan yang telah berhasil dilakukan dan tersimpan secara otomatis.

![Halaman Riwayat](screenshots/riwayat.png)

### D. Halaman Favorit

Halaman yang menampilkan hasil terjemahan yang telah disimpan oleh pengguna sebagai favorit.

![Halaman Favorit](screenshots/favorit.png)

### E. Halaman Panduan

Halaman yang berisi petunjuk penggunaan dan informasi fitur-fitur aplikasi LingoSpace.

![Halaman Panduan](C:\Users\INTAN\OneDrive\Pictures\Screenshots 1\Screenshot 2026-12-04 142948.png)

## 10. Kelebihan Aplikasi

- Memiliki tampilan antarmuka yang sederhana dan mudah digunakan.
- Menyediakan 37 pilihan bahasa.
- Memiliki fitur penerjemahan menggunakan layanan API.
- Menyediakan fitur riwayat dan favorit.
- Memiliki fitur salin hasil terjemahan.
- Proses penerjemahan dijalankan di latar belakang agar antarmuka tetap responsif.
- Data riwayat dan favorit disimpan secara lokal pada perangkat pengguna.

## 11. Kekurangan Aplikasi

- Membutuhkan koneksi internet untuk melakukan penerjemahan.
- Bergantung pada ketersediaan layanan MyMemory Translation API.
- Layanan gratis memiliki batas penggunaan.
- Tidak semua pasangan bahasa dijamin memiliki hasil terjemahan yang tersedia.
- Kualitas hasil terjemahan dapat berbeda bergantung pada bahasa dan konteks kalimat.
- Panjang teks masukan dibatasi hingga 450 byte UTF-8.

## 12. Kesimpulan

LingoSpace merupakan aplikasi desktop penerjemah multibahasa berbasis Java Swing yang memanfaatkan MyMemory Translation API. Aplikasi ini menyediakan berbagai fitur, seperti penerjemahan teks, tukar bahasa, hapus teks, salin hasil, riwayat, favorit, dan panduan penggunaan.

Melalui pengembangan aplikasi ini, konsep pemrograman Java, pembuatan antarmuka grafis, penggunaan HTTP request, pengolahan JSON, pemrosesan di latar belakang, serta penyimpanan data menggunakan file dapat diterapkan dalam sebuah aplikasi desktop.

Dengan adanya LingoSpace, diharapkan pengguna dapat melakukan penerjemahan teks dengan lebih mudah dan mengelola hasil terjemahan sesuai kebutuhan.

---

**LingoSpace – Multilingual Translation Made Simple.**

Dibuat menggunakan Java dan IntelliJ IDEA.