# 🌐 LingoSpace
### *Explore Words, Connect Worlds.*

**LingoSpace – Kamus Mini Inggris–Indonesia** merupakan aplikasi desktop berbasis Java Swing yang dikembangkan untuk membantu pengguna mencari arti kosakata bahasa Inggris dan bahasa Indonesia secara praktis.

Aplikasi ini menggunakan kamus internal berbasis `HashMap` yang ditanamkan langsung ke dalam program. Dengan demikian, pengguna dapat mencari arti kata tanpa membutuhkan koneksi internet maupun layanan API eksternal.

> 💜 Satu kata membuka pemahaman, satu bahasa menghubungkan dunia.

---

## 👥 Identitas Kelompok

| Keterangan      | Identitas |
|-----------------|---|
 |
| Nama Anggota    | Nur Hatifah Hasanah |
| NIM             | 202510370110189 |
| Nama Anggota    | Intan Retno Anjani |
| NIM             | 202510370110176 |
| Program Studi   | Teknik Informatika |
| Universitas     | Universitas Muhammadiyah Malang |

## 📖 1. Deskripsi Aplikasi

LingoSpace merupakan aplikasi kamus mini digital yang menyediakan penerjemahan kosakata dari bahasa Inggris ke bahasa Indonesia maupun sebaliknya.

Aplikasi ini dirancang sebagai media pencarian kosakata yang sederhana dan mudah digunakan. Pengguna dapat memasukkan kata, memilih bahasa asal dan bahasa tujuan, kemudian memperoleh arti dari kata tersebut berdasarkan data kamus yang tersedia.

LingoSpace memiliki kamus internal yang disimpan menggunakan struktur data `HashMap`. Seluruh data kosakata dimasukkan langsung ke dalam kode program sehingga aplikasi dapat digunakan secara offline tanpa bergantung pada koneksi internet.

Selain pencarian kosakata, LingoSpace juga menyediakan fitur daftar kosakata, riwayat pencarian, favorit, dan panduan penggunaan.

## 🎯 2. Tujuan Pembuatan

Pembuatan aplikasi LingoSpace memiliki beberapa tujuan:

1. Mempermudah pengguna dalam mencari arti kosakata bahasa Inggris dan Indonesia.
2. Menyediakan kamus digital yang dapat digunakan tanpa koneksi internet.
3. Membantu pengguna mempelajari dan mengenali kosakata dari dua bahasa.
4. Menerapkan struktur data `HashMap` untuk menyimpan dan mencari pasangan kata.
5. Menerapkan konsep pemrograman berorientasi objek menggunakan Java.
6. Mengembangkan aplikasi desktop dengan antarmuka grafis menggunakan Java Swing.
7. Menerapkan penyimpanan data menggunakan File I/O untuk fitur riwayat dan favorit.

## 📚 3. Kamus Internal LingoSpace

Kamus merupakan komponen utama dalam aplikasi LingoSpace. Kamus berfungsi sebagai tempat penyimpanan pasangan kosakata bahasa Inggris dan bahasa Indonesia yang digunakan sebagai sumber pencarian arti kata.

Pada versi ini, LingoSpace memiliki **100 pasangan kosakata** yang ditanamkan langsung ke dalam program.

### Tujuan penggunaan kamus

- Menyediakan kumpulan kosakata yang dapat dicari secara offline.
- Menjadi sumber data utama dalam proses penerjemahan.
- Mempermudah pencarian arti kata dalam dua arah bahasa.
- Menjadi dasar pengembangan kosakata pada versi berikutnya.

### Cara kerja kamus

1. Program memuat seluruh pasangan kosakata ketika aplikasi dijalankan.
2. Data bahasa Inggris dan Indonesia disimpan menggunakan dua `HashMap`.
3. Pengguna memilih bahasa asal dan bahasa tujuan.
4. Pengguna memasukkan kata atau frasa yang ingin dicari.
5. Program menggunakan method `get()` untuk mencari pasangan arti.
6. Jika kata ditemukan, hasilnya ditampilkan.
7. Jika kata tidak ditemukan, program menampilkan pesan bahwa kata belum tersedia di kamus.

### Contoh kosakata

| Bahasa Inggris | Bahasa Indonesia |
|---|---|
| Hello | Halo |
| Good morning | Selamat pagi |
| Thank you | Terima kasih |
| Beautiful | Cantik |
| Knowledge | Pengetahuan |
| Student | Mahasiswa |
| University | Universitas |
| Computer | Tidak tersedia pada kamus versi ini |

*Contoh di atas mengikuti data yang benar-benar dimasukkan ke dalam program.*

## ⚙️ 4. Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama |
| Java Swing | Membuat antarmuka grafis aplikasi |
| IntelliJ IDEA | Menulis, mengembangkan, dan menjalankan program |
| HashMap | Menyimpan serta mencari pasangan kosakata |
| Map | Mengakses pasangan data kamus |
| File I/O | Menyimpan dan membaca riwayat serta favorit |
| Exception Handling | Menangani kondisi kata yang tidak ditemukan dan kesalahan penyimpanan |

## ✨ 5. Fitur Aplikasi

### 🏠 A. Beranda

Halaman utama yang menampilkan pengenalan aplikasi, jumlah kosakata yang tersedia, dan tombol untuk mulai mencari kata.

**Fungsi:** Memberikan informasi awal serta akses menuju halaman penerjemahan.

### 🔄 B. Terjemahkan

Fitur utama untuk mencari arti kata bahasa Inggris ke bahasa Indonesia maupun sebaliknya.

**Cara penggunaan:**
1. Buka menu Terjemahkan.
2. Pilih bahasa asal.
3. Pilih bahasa tujuan.
4. Masukkan kata atau frasa yang ingin dicari.
5. Tekan tombol Terjemahkan.
6. Hasil pencarian akan ditampilkan.

### 🔃 C. Tukar Bahasa

Digunakan untuk menukar posisi bahasa asal dan bahasa tujuan.

**Cara penggunaan:**
1. Tentukan bahasa asal dan tujuan.
2. Tekan tombol Tukar.
3. Kedua pilihan bahasa akan bertukar secara otomatis.

### 🧹 D. Hapus

Digunakan untuk mengosongkan teks masukan dan hasil pencarian sehingga pengguna dapat melakukan pencarian baru.

### ⭐ E. Simpan Favorit

Digunakan untuk menyimpan kata atau hasil pencarian yang dianggap penting.

**Cara penggunaan:**
1. Cari kata terlebih dahulu.
2. Tekan tombol Simpan Favorit.
3. Data akan disimpan ke file `favorit.txt`.
4. Hasil yang disimpan dapat dilihat melalui menu Favorit.

### 📋 F. Salin Hasil

Digunakan untuk menyalin hasil pencarian ke clipboard komputer agar dapat ditempelkan ke aplikasi lain.

### 🕘 G. Riwayat

Menampilkan catatan pencarian yang berhasil dilakukan oleh pengguna.

Setiap pencarian yang berhasil akan disimpan secara otomatis ke file `riwayat.txt`.

### 📖 H. Daftar Kosakata

Menampilkan seluruh pasangan kosakata yang tersedia dalam kamus internal LingoSpace.

### ❔ I. Panduan

Menyediakan petunjuk penggunaan aplikasi, penjelasan fitur, teknologi yang digunakan, dan cara kerja HashMap.

## 🔍 6. Cara Kerja Sistem

Secara umum, sistem LingoSpace bekerja melalui tahapan berikut:

1. **Inisialisasi:** Program memuat pasangan kosakata ke dalam dua HashMap.
2. **Pemilihan bahasa:** Pengguna menentukan bahasa asal dan tujuan.
3. **Input:** Pengguna memasukkan kata atau frasa.
4. **Pencarian:** Program mencari kata menggunakan method `get()`.
5. **Pemeriksaan hasil:** Program memeriksa apakah kata tersedia dalam kamus.
6. **Penampilan hasil:** Jika ditemukan, arti kata ditampilkan pada halaman penerjemahan.
7. **Penyimpanan:** Pencarian berhasil dicatat dalam riwayat, sedangkan favorit disimpan berdasarkan pilihan pengguna.

### Contoh penerapan HashMap

java
englishToIndonesian.put( hello, halo);

String result = englishToIndonesian.get(hello);


Pada contoh tersebut, method `put()` digunakan untuk menyimpan pasangan kata, sedangkan method `get()` digunakan untuk mencari arti berdasarkan kata yang dimasukkan.

## 🗂️ 7. Struktur Project

```text
LingoSpace/
│
├── src/
│   └── LingoSpace.java
│
├── screenshots/
│   ├── beranda.png
│   ├── terjemahkan.png
│   ├── daftar-kosakata.png
│   ├── riwayat.png
│   ├── favorit.png
│   └── panduan.png
│
└── README.md
```

Data riwayat dan favorit disimpan secara otomatis pada folder `.lingospace` di direktori pengguna komputer.

```text
.lingospace/
├── riwayat.txt
└── favorit.txt
```

## 🚀 8. Cara Menjalankan Aplikasi

1. Pastikan Java Development Kit (JDK) sudah terpasang.
2. Clone repository LingoSpace:

```bash
git clone https://github.com/USERNAME/NAMA-REPOSITORY.git
```

3. Buka project menggunakan IntelliJ IDEA.
4. Buka file `LingoSpace.java`.
5. Jalankan program menggunakan tombol Run.
6. Tunggu sampai halaman Beranda ditampilkan.
7. Pilih menu Terjemahkan untuk mulai mencari kosakata.

**Kebutuhan sistem:**
- Java Development Kit (JDK).
- IntelliJ IDEA atau IDE Java lainnya.
- Sistem operasi yang mendukung Java Swing.

## 🖼️ 9. Dokumentasi Screenshot

### Beranda

![Beranda](Beranda.png)

*Halaman utama aplikasi LingoSpace.*

### Terjemahkan

![Terjemahkan](Terjemahan.png)

*Halaman pencarian arti kosakata.*

### Daftar Kosakata

![Daftar Kosakata](Daftar_Kosakata.png)

*Menampilkan kumpulan kosakata yang tersedia.*

### Riwayat

![Riwayat](Riwayat_Terjemahan.png)

*Menampilkan catatan pencarian sebelumnya.*

### Favorit

![Favorit](Favorit.png)

*Menampilkan kosakata yang disimpan pengguna.*

### Panduan

![Panduan](Panduan_Pengguna.png)

*Menampilkan petunjuk penggunaan aplikasi.*

## 🌟 10. Kelebihan dan Keterbatasan

### Kelebihan
- Dapat digunakan secara offline.
- Tidak membutuhkan API Key atau layanan eksternal.
- Memiliki kamus internal dua arah.
- Menyediakan daftar kosakata.
- Memiliki fitur riwayat dan favorit.
- Memiliki fitur tukar bahasa dan salin hasil.
- Antarmuka sederhana dan mudah digunakan.

### Keterbatasan
- Jumlah kosakata masih terbatas pada data yang dimasukkan.
- Pencarian menggunakan kecocokan kata atau frasa secara utuh.
- Belum mendukung penerjemahan kalimat panjang secara menyeluruh.
- Kata yang tidak tersedia di kamus tidak dapat diterjemahkan.

## 📝 11. Kesimpulan

LingoSpace merupakan aplikasi kamus mini berbasis Java Swing yang dirancang untuk membantu pengguna mencari arti kosakata bahasa Inggris dan bahasa Indonesia secara offline.

Dengan menggunakan struktur data HashMap, aplikasi dapat menyimpan dan mencari pasangan kosakata dalam dua arah. Fitur tambahan seperti daftar kosakata, riwayat, favorit, dan panduan melengkapi fungsi aplikasi agar lebih mudah digunakan.

Pengembangan aplikasi ini menjadi penerapan konsep pemrograman Java, struktur data, antarmuka grafis, exception handling, serta pengelolaan file secara lokal.

---

### 💜 LingoSpace
**Explore Words, Connect Worlds.**

*Built with Java. Designed for Learning. Made to Connect.*