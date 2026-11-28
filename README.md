
<!-- ================================================== -->
<!--                     HEADER                         -->
<!-- ================================================== -->

<p align="center">
  <img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:211B35,50:71539D,100:B49AD8&height=240&section=header&text=Sweetbite%20Cookies&fontSize=42&fontColor=FFFFFF&fontAlignY=35&desc=Java%20Desktop%20Application&descSize=19&descAlignY=55" alt="Sweetbite Cookies Banner"/>
</p>

<h2 align="center">Sistem Transaksi Pembelian Cookies</h2>

<p align="center">
  Java Development • Object-Oriented Programming • Database Integration
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-B07219?style=for-the-badge&logo=openjdk&logoColor=white"/>
  <img src="https://img.shields.io/badge/JavaFX-71539D?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Project-Academic%20Project-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/Category-Desktop%20Application-9575CD?style=flat-square"/>
  <img src="https://img.shields.io/badge/Semester-3-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/Type-Individual%20Project-9575CD?style=flat-square"/>
</p>

<p align="center">
  <a href="#tentang-project">Tentang Project</a> •
  <a href="#fitur-utama">Fitur</a> •
  <a href="#daftar-produk">Produk</a> •
  <a href="#alur-aplikasi">Alur Sistem</a> •
  <a href="#database">Database</a> •
  <a href="#pengujian-fungsional">Pengujian</a> •
  <a href="#teknologi-dan-tools">Teknologi</a>
</p>

---

<!-- ================================================== -->
<!--                    ABOUT PROJECT                   -->
<!-- ================================================== -->

## Tentang Project

**Sweetbite Cookies** merupakan aplikasi desktop berbasis Java yang dirancang untuk membantu proses transaksi pembelian cookies secara terstruktur.

Aplikasi ini menyediakan antarmuka grafis yang memungkinkan pengguna memasukkan identitas pembeli, memilih jenis dan varian rasa cookies, menentukan jumlah pembelian, serta melakukan pembayaran.

Sistem mendukung perhitungan total harga, diskon, uang kembalian, validasi input, dan pembuatan struk pembelian. Data transaksi yang berhasil diproses disimpan ke dalam database PostgreSQL.

Project ini dikembangkan sebagai proyek akhir individu mata kuliah **Pemrograman Berorientasi Projek (CR001)** pada program studi Teknik Informatika, Universitas Esa Unggul.

| Informasi | Keterangan |
| :--- | :--- |
| Nama Project | Sweetbite Cookies |
| Jenis Aplikasi | Desktop Application |
| Kategori | Purchase Transaction System |
| Mata Kuliah | Pemrograman Berorientasi Projek |
| Semester | 3 |
| Jenis Project | Individual Academic Project |
| Bahasa Pemrograman | Java |
| Graphical User Interface | JavaFX dan FXML |
| Database | PostgreSQL |

---

<!-- ================================================== -->
<!--                    PROJECT OBJECTIVES              -->
<!-- ================================================== -->

## Tujuan Pengembangan

- Menerapkan konsep pemrograman Java dalam pengembangan aplikasi desktop.
- Mengembangkan antarmuka grafis yang mendukung interaksi pengguna.
- Mempelajari pemrograman berorientasi objek melalui pemodelan produk.
- Mengimplementasikan logika perhitungan transaksi pembelian.
- Menerapkan validasi input dan penanganan kesalahan.
- Mengintegrasikan aplikasi dengan database PostgreSQL.
- Mendokumentasikan hasil implementasi dan pengujian aplikasi.

---

<!-- ================================================== -->
<!--                     MAIN FEATURES                  -->
<!-- ================================================== -->

## Fitur Utama

| Fitur | Deskripsi |
| :--- | :--- |
| Identitas Pembeli | Memasukkan nama pembeli sebelum melakukan transaksi. |
| Pemilihan Jenis Cookies | Menampilkan pilihan jenis cookies yang tersedia. |
| Pemilihan Varian Rasa | Menyesuaikan daftar rasa berdasarkan jenis cookies yang dipilih. |
| Jumlah Pembelian | Memasukkan jumlah produk yang ingin dibeli. |
| Perhitungan Harga | Menghitung total harga pembelian secara otomatis. |
| Perhitungan Diskon | Menghitung diskon sesuai aturan transaksi. |
| Validasi Input | Memeriksa kelengkapan dan kesesuaian data masukan. |
| Validasi Pembayaran | Memastikan uang pembayaran mencukupi total transaksi. |
| Perhitungan Kembalian | Menghitung selisih pembayaran dengan total harga. |
| Struk Pembelian | Menampilkan informasi transaksi yang berhasil diproses. |
| Penyimpanan Database | Menyimpan data pembelian ke PostgreSQL. |

---

<!-- ================================================== -->
<!--                      PRODUCTS                      -->
<!-- ================================================== -->

## Daftar Produk

Aplikasi menyediakan tiga jenis produk cookies dengan pilihan varian rasa yang berbeda.

### 01 — Cookies

- Classic Original
- Original Chocolate Chip
- Double Chocolate Chip
- Matcha with Chocolate Chip
- Red Velvet with Chocolate Chip

### 02 — Soft Butter Cookies

- Classic Original
- Original Chocolate Chip
- Double Chocolate Chip

### 03 — Paket Cookies Mini

- Classic Original
- Original Chocolate Chip
- Double Chocolate Chip

### Ketersediaan Varian Rasa

| Varian Rasa | Cookies | Soft Butter Cookies | Paket Cookies Mini |
| :--- | :---: | :---: | :---: |
| Classic Original | ✓ | ✓ | ✓ |
| Original Chocolate Chip | ✓ | ✓ | ✓ |
| Double Chocolate Chip | ✓ | ✓ | ✓ |
| Matcha with Chocolate Chip | ✓ | — | — |
| Red Velvet with Chocolate Chip | ✓ | — | — |

Pilihan varian rasa pada antarmuka aplikasi menyesuaikan jenis produk yang dipilih oleh pengguna.

---

<!-- ================================================== -->
<!--                    APPLICATION FLOW                -->
<!-- ================================================== -->

## Alur Aplikasi

```mermaid
flowchart TD
    A([Mulai]) --> B[Input Nama Pembeli]
    B --> C[Pilih Jenis Cookies]
    C --> D[Pilih Varian Rasa]
    D --> E[Masukkan Jumlah Pembelian]
    E --> F[Perhitungan Total Harga]
    F --> G[Masukkan Uang Pembayaran]
    G --> H{Input Valid?}

    H -->|Tidak| I[Tampilkan Pesan Kesalahan]
    I --> J[Perbaiki Data]
    J --> B

    H -->|Ya| K{Pembayaran Cukup?}

    K -->|Tidak| L[Tampilkan Pesan Uang Tidak Cukup]
    L --> G

    K -->|Ya| M[Hitung Kembalian]
    M --> N[Proses Transaksi]
    N --> O[Simpan Data ke Database]
    O --> P[Tampilkan Struk Pembelian]
    P --> Q([Selesai])

    classDef main fill:#71539D,color:#ffffff,stroke:#71539D
    classDef process fill:#9575CD,color:#ffffff,stroke:#9575CD
    classDef decision fill:#D8C4EF,color:#211B35,stroke:#71539D
    classDef error fill:#FDE2E2,color:#9B1C1C,stroke:#DDA0A0

    class A,Q main
    class B,C,D,E,F,G,J,M,N,O,P process
    class H,K decision
    class I,L error
```

Diagram tersebut menggambarkan alur umum transaksi berdasarkan dokumentasi penggunaan aplikasi.

---

<!-- ================================================== -->
<!--                    OOP STRUCTURE                   -->
<!-- ================================================== -->

## Struktur Pemrograman Berorientasi Objek

Project ini memiliki beberapa class Java yang memisahkan bagian antarmuka aplikasi, model produk, aturan harga, dan pengelolaan database.

| Class | Peran dalam Struktur Project |
| :--- | :--- |
| `Main.java` | Bagian utama aplikasi. |
| `SweetBiteController.java` | Controller yang berkaitan dengan interaksi antarmuka pengguna. |
| `DatabaseHelper.java` | Class pendukung pengelolaan koneksi database. |
| `CookiesBase.java` | Class dasar dalam pemodelan produk cookies. |
| `RegularCookies.java` | Class yang berkaitan dengan produk cookies reguler. |
| `MiniPackCookies.java` | Class yang berkaitan dengan produk cookies kemasan mini. |
| `Pricing7.java` | Class atau komponen yang berkaitan dengan aturan harga. |
| `hello.fxml` | File rancangan antarmuka grafis aplikasi. |

### Fokus Pembelajaran OOP

- Class dan object.
- Pemodelan produk.
- Pemisahan tanggung jawab antarclass.
- Pengelolaan atribut dan perilaku objek.
- Pengelolaan logika transaksi.
- Integrasi antarmuka dengan logika program.

Source code dapat dipelajari melalui folder berikut:

<p>
  <a href="./src/app">
    <img src="https://img.shields.io/badge/Application-Lihat%20Source%20Code-71539D?style=for-the-badge&logo=java&logoColor=white"/>
  </a>
  <a href="./src/projek">
    <img src="https://img.shields.io/badge/Product%20Classes-Lihat%20Source%20Code-9575CD?style=for-the-badge"/>
  </a>
</p>

---

<!-- ================================================== -->
<!--                    SYSTEM OVERVIEW                 -->
<!-- ================================================== -->

## Gambaran Arsitektur Aplikasi

```mermaid
flowchart TD
    A[Pengguna] --> B[JavaFX dan FXML]
    B --> C[SweetBiteController]
    C --> D[Model Produk dan Logika Harga]
    C --> E[DatabaseHelper]
    E --> F[(PostgreSQL)]
    F -.-> G[pgAdmin dan SQL Shell]

    classDef user fill:#211B35,color:#ffffff,stroke:#211B35
    classDef app fill:#71539D,color:#ffffff,stroke:#71539D
    classDef logic fill:#9575CD,color:#ffffff,stroke:#9575CD
    classDef db fill:#4169E1,color:#ffffff,stroke:#4169E1

    class A user
    class B,C app
    class D,E logic
    class F,G db
```

Diagram ini merupakan gambaran konseptual pembagian komponen berdasarkan struktur repository dan dokumentasi project.

| Komponen | Teknologi | Fungsi |
| :--- | :--- | :--- |
| Presentation | JavaFX dan FXML | Antarmuka aplikasi. |
| Application Logic | Java | Pengelolaan input dan proses transaksi. |
| Product Model | Java Classes | Pemodelan produk dan aturan harga. |
| Database Access | DatabaseHelper | Pengelolaan akses database. |
| Data Storage | PostgreSQL | Penyimpanan data transaksi. |

---

<!-- ================================================== -->
<!--                       DATABASE                     -->
<!-- ================================================== -->

## Database

Sweetbite Cookies menggunakan PostgreSQL sebagai database untuk menyimpan data transaksi pembelian.

<p>
  <img src="https://img.shields.io/badge/Database-PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white"/>
  <img src="https://img.shields.io/badge/Management-pgAdmin-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/Query-SQL-9575CD?style=flat-square"/>
</p>

### Informasi Database

| Informasi | Keterangan |
| :--- | :--- |
| Database Management System | PostgreSQL |
| Nama Database | `db_sweetbite` |
| Nama Tabel | `pembelian` |
| Database Tools | SQL Shell dan pgAdmin |

### Struktur Data Pembelian

| Kolom | Keterangan |
| :--- | :--- |
| `id` | Identitas unik transaksi. |
| `nama_pembeli` | Nama pembeli. |
| `jenis_cookies` | Jenis produk yang dipilih. |
| `varian_rasa` | Varian rasa cookies. |
| `jumlah` | Jumlah produk yang dibeli. |
| `total_bayar` | Total nilai pembelian. |
| `tanggal` | Waktu pencatatan transaksi. |

Database digunakan untuk mendokumentasikan transaksi pembelian yang telah berhasil diproses melalui aplikasi.

### Pengelolaan Database

- Pembuatan database PostgreSQL.
- Pembuatan tabel pembelian.
- Penyimpanan data transaksi.
- Penampilan data menggunakan SQL Shell.
- Pemeriksaan data transaksi melalui pgAdmin.

---

<!-- ================================================== -->
<!--                    FUNCTIONAL TESTING              -->
<!-- ================================================== -->

## Pengujian Fungsional

Pengujian dilakukan terhadap beberapa skenario penggunaan aplikasi berdasarkan dokumentasi proyek akhir.

Pengujian berfokus pada validasi input, pemilihan produk, perhitungan harga, pembayaran, dan penyimpanan hasil transaksi.

| ID | Skenario Pengujian | Hasil yang Didokumentasikan |
| :---: | :--- | :--- |
| TC-01 | Memilih jenis cookies | Pilihan jenis cookies tersedia. |
| TC-02 | Memilih jenis produk yang berbeda | Daftar varian rasa menyesuaikan produk. |
| TC-03 | Mengisi jumlah cookies dengan huruf saat data belum lengkap | Muncul pesan "Mohon lengkapi semua data!". |
| TC-04 | Data pembelian belum lengkap | Muncul pesan "Mohon lengkapi semua data!". |
| TC-05 | Mengisi jumlah pembelian dengan benar | Total harga ditampilkan secara otomatis. |
| TC-06 | Uang pembayaran kurang | Muncul pesan "Uang tidak cukup!". |
| TC-07 | Memasukkan huruf pada kolom pembayaran | Muncul pesan bahwa input angka harus valid. |
| TC-08 | Seluruh data dan pembayaran valid | Struk pembelian berhasil ditampilkan. |
| TC-09 | Transaksi berhasil diproses | Data pembelian tercatat pada database. |

> Tabel pengujian ini disusun berdasarkan skenario dan hasil yang terdapat dalam laporan akhir project, bukan hasil pengujian ulang atau automated testing.

---

<!-- ================================================== -->
<!--                    APPLICATION UI                  -->
<!-- ================================================== -->

## Antarmuka Aplikasi

Sweetbite Cookies menggunakan Graphical User Interface (GUI) untuk mempermudah pengguna dalam melakukan transaksi.

Komponen antarmuka mencakup:

- Form nama pembeli.
- Dropdown jenis cookies.
- Dropdown varian rasa.
- Form jumlah pembelian.
- Informasi total harga.
- Form uang pembayaran.
- Tombol proses pembelian.
- Area struk pembelian.

Antarmuka aplikasi menggunakan nuansa warna cokelat dan oranye yang menyesuaikan identitas produk Sweetbite Cookies.

<!--
Dokumentasi screenshot dapat ditambahkan setelah
gambar hasil implementasi diunggah ke repository.

### Tampilan Utama

<p align="center">
  <img width="80%" src="./docs/screenshots/main-page.png"/>
</p>

### Pemilihan Produk

<p align="center">
  <img width="80%" src="./docs/screenshots/product-selection.png"/>
</p>

### Validasi Pembayaran

<p align="center">
  <img width="80%" src="./docs/screenshots/payment-validation.png"/>
</p>

### Struk Pembelian

<p align="center">
  <img width="80%" src="./docs/screenshots/receipt.png"/>
</p>

Pastikan data pribadi pembeli dan kredensial database
tidak ditampilkan pada screenshot yang diunggah.
-->

---

<!-- ================================================== -->
<!--                    PROJECT STRUCTURE               -->
<!-- ================================================== -->

## Struktur Project

```text
Sweetbite-Cookies-Java/
│
├── .vscode/
│
└── src/
    │
    ├── app/
    │   ├── DatabaseHelper.java
    │   ├── Main.java
    │   ├── SweetBiteController.java
    │   └── hello.fxml
    │
    └── projek/
        ├── CookiesBase.java
        ├── MiniPackCookies.java
        ├── Pricing7.java
        └── RegularCookies.java
```

| Folder | Keterangan |
| :--- | :--- |
| `.vscode` | Konfigurasi lingkungan pengembangan Visual Studio Code. |
| `src/app` | Bagian aplikasi, controller, GUI, dan pengelolaan database. |
| `src/projek` | Class produk dan komponen logika harga. |

Struktur di atas menampilkan folder dan file utama yang berkaitan dengan pengembangan aplikasi.

---

<!-- ================================================== -->
<!--                    TECHNOLOGY STACK                -->
<!-- ================================================== -->

## Teknologi dan Tools

### Bahasa Pemrograman dan Framework

<p>
  <img src="https://skillicons.dev/icons?i=java" alt="Java"/>
</p>

<p>
  <img src="https://img.shields.io/badge/Java-71539D?style=flat-square&logo=openjdk&logoColor=white"/>
  <img src="https://img.shields.io/badge/JavaFX-9575CD?style=flat-square"/>
  <img src="https://img.shields.io/badge/FXML-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/Object%20Oriented%20Programming-9575CD?style=flat-square"/>
</p>

### Database

<p>
  <img src="https://skillicons.dev/icons?i=postgres" alt="PostgreSQL"/>
</p>

<p>
  <img src="https://img.shields.io/badge/PostgreSQL-71539D?style=flat-square&logo=postgresql&logoColor=white"/>
  <img src="https://img.shields.io/badge/pgAdmin-9575CD?style=flat-square"/>
  <img src="https://img.shields.io/badge/SQL%20Shell-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/SQL-9575CD?style=flat-square"/>
</p>

### Development Tools

<p>
  <img src="https://skillicons.dev/icons?i=vscode,git,github" alt="Development Tools"/>
</p>

<p>
  <img src="https://img.shields.io/badge/Visual%20Studio%20Code-71539D?style=flat-square"/>
  <img src="https://img.shields.io/badge/Git-9575CD?style=flat-square&logo=git&logoColor=white"/>
  <img src="https://img.shields.io/badge/GitHub-71539D?style=flat-square&logo=github&logoColor=white"/>
</p>

---

<!-- ================================================== -->
<!--                    GETTING STARTED                 -->
<!-- ================================================== -->

## Panduan Menjalankan Aplikasi

### Prasyarat

Lingkungan pengembangan aplikasi membutuhkan:

- Java Development Kit (JDK).
- JavaFX SDK yang kompatibel.
- Visual Studio Code atau Java IDE.
- PostgreSQL.
- PostgreSQL JDBC Driver untuk koneksi database Java.
- pgAdmin atau SQL Shell.
- Git.

### 1. Clone Repository

```bash
git clone https://github.com/adeliarizkycantika/Sweetbite-Cookies-Java.git
```

### 2. Masuk ke Folder Project

```bash
cd Sweetbite-Cookies-Java
```

### 3. Konfigurasi Lingkungan Java

- Buka folder project melalui Visual Studio Code.
- Pastikan JDK tersedia.
- Sesuaikan konfigurasi JavaFX SDK.
- Pastikan library JavaFX dan PostgreSQL JDBC Driver tersedia pada classpath atau module path yang sesuai.

### 4. Konfigurasi Database

- Pastikan PostgreSQL tersedia.
- Siapkan database `db_sweetbite`.
- Siapkan tabel `pembelian`.
- Sesuaikan konfigurasi koneksi pada `DatabaseHelper.java` dengan lingkungan lokal.

Gunakan kredensial database milik sendiri dan jangan mengunggah password asli ke repository publik.

### 5. Menjalankan Aplikasi

Buka file utama aplikasi:

```text
src/app/Main.java
```

Jalankan melalui konfigurasi Java dan JavaFX pada IDE yang digunakan.

> Panduan ini merupakan gambaran umum setup aplikasi. Versi JDK, JavaFX, JDBC Driver, konfigurasi database, dan perintah menjalankan aplikasi perlu disesuaikan dengan lingkungan pengembangan masing-masing. Panduan belum diverifikasi melalui pengujian instalasi ulang.

---

<!-- ================================================== -->
<!--                    LEARNING OUTCOMES               -->
<!-- ================================================== -->

## Kompetensi yang Dikembangkan

| Bidang | Fokus Pengembangan |
| :--- | :--- |
| Java Programming | Pengembangan logika aplikasi menggunakan Java. |
| Object-Oriented Programming | Pemodelan produk melalui class dan object. |
| Desktop Application Development | Pengembangan aplikasi desktop berbasis GUI. |
| User Interface Development | Pembuatan antarmuka menggunakan JavaFX dan FXML. |
| Database Management | Pengelolaan database PostgreSQL. |
| Database Integration | Integrasi aplikasi dengan penyimpanan data. |
| Business Logic | Perhitungan harga, diskon, pembayaran, dan kembalian. |
| Input Validation | Validasi kelengkapan dan kesesuaian data. |
| Functional Testing | Pengujian skenario penggunaan aplikasi. |
| Software Documentation | Dokumentasi hasil implementasi project. |

---

<!-- ================================================== -->
<!--                    FUTURE DEVELOPMENT              -->
<!-- ================================================== -->

## Rencana Pengembangan

Beberapa kemungkinan pengembangan aplikasi pada masa mendatang:

- [ ] Pengelolaan data produk dan harga secara dinamis.
- [ ] Pengelolaan stok cookies.
- [ ] Riwayat transaksi pada antarmuka aplikasi.
- [ ] Pencarian dan filter data pembelian.
- [ ] Laporan penjualan berdasarkan periode.
- [ ] Ekspor struk pembelian.
- [ ] Autentikasi pengguna atau kasir.
- [ ] Penyempurnaan desain antarmuka.
- [ ] Pengujian otomatis.

Fitur tersebut merupakan usulan pengembangan lanjutan dan bukan fitur yang diklaim sudah tersedia pada project saat ini.

---

<!-- ================================================== -->
<!--                    DEVELOPER                       -->
<!-- ================================================== -->

## Pengembang

**Adelia Rizky Cantika**

Mahasiswa S1 Teknik Informatika  
Fakultas Ilmu Komputer  
Universitas Esa Unggul

Project ini merupakan bagian dari portofolio akademik dan pengembangan kompetensi dalam bidang Software Engineering, Java Programming, Desktop Application Development, serta Database Management.

<p>
  <a href="https://github.com/adeliarizkycantika">
    <img src="https://img.shields.io/badge/GitHub-211B35?style=for-the-badge&logo=github&logoColor=white"/>
  </a>
  <a href="mailto:adeliarizkycantikaa@gmail.com">
    <img src="https://img.shields.io/badge/Email-71539D?style=for-the-badge&logo=gmail&logoColor=white"/>
  </a>
  <a href="https://orcid.org/0009-0006-9358-3920">
    <img src="https://img.shields.io/badge/ORCID-A6CE39?style=for-the-badge&logo=orcid&logoColor=white"/>
  </a>
</p>

---

<!-- ================================================== -->
<!--                       FOOTER                       -->
<!-- ================================================== -->

<p align="center">
  <i>Baked with Love, Served with Joy.</i>
</p>

<p align="center">
  <strong>Keep Learning • Keep Building • Keep Growing</strong>
</p>

<p align="center">
  <img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:211B35,50:71539D,100:B49AD8&height=110&section=footer" alt="Footer"/>
</p>
