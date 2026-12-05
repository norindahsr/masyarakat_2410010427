# Aplikasi Data Kependudukan Masyarakat

Aplikasi desktop berbasis **Java Swing** untuk mengelola data kependudukan (warga, Kartu Keluarga, KTP, dan SKPA) dengan database **MySQL**. Setiap modul mendukung operasi CRUD (Simpan, Ubah, Hapus) dan menampilkan data dalam tabel.

## Identitas

| | |
|---|---|
| **Nama** | Nor Indah Sari |
| **NPM** | 2410010427 |
| **Kelas** | 5E |
| **Proyek** | masyarakat_2410010427 |

## Fitur

Dari **Halaman Utama**, pengguna dapat membuka 6 form berikut:

| Form | Tabel | Primary key | Keterangan |
|---|---|---|---|
| Form Warga | `warga` | `Kd_Warga` | Data lengkap warga: NIK, nama, TTL, jenis kelamin, agama, golongan darah, pekerjaan, status pernikahan, alamat, RT/RW, status tempat tinggal, pendidikan, serta data ibu dan ayah |
| Form Kartu Keluarga | `kartu_keluarga` | `No_KK` | Kode warga, tanggal daftar, status KK |
| Form KTP | `kartu_tanda_penduduk` | `NIK` | Kode warga, tanggal daftar, tanggal akhir, status KTP |
| Form KK Hubungan | `kk_hubungan` | `Kd_KK_Hub` | Hubungan warga dalam suatu KK |
| Form SKPA | `skpa` | `No_Reg_SKPA` | Nomor KK, tanggal daftar, nomor telepon, status KK, status SKPA |
| Form SKPA Hubungan | `skpa_hubungan` | `No_SKPA_Hub` | Hubungan warga dengan registrasi SKPA |

Fitur umum:

- **Simpan**: menambah data baru, dengan pengecekan duplikasi berdasarkan primary key.
- **Ubah**: memperbarui data yang sudah ada.
- **Hapus**: menghapus data.
- **Tabel data**: menampilkan seluruh isi tabel, dan memilih baris akan mengisi form.
- **Validasi tanggal**: format harus `yyyy-mm-dd` (boleh dikosongkan).
- Kolom yang dikosongkan disimpan sebagai `NULL`.
- Query memakai `PreparedStatement`.

## Teknologi

- Java (project NetBeans/Ant, `javac.source=25`)
- Java Swing (GUI, tampilan Nimbus)
- MySQL dengan **MySQL Connector/J** (`com.mysql.cj.jdbc.Driver`)
- Git dan GitHub

## Struktur Proyek

```
masyarakat_2410010427/
├── src/
│   ├── praktekpbo/
│   │   └── Praktekpbo.java      # Main class, membuka frameUtama
│   ├── crud/
│   │   └── crud.java            # Koneksi database dan semua operasi CRUD
│   └── frame/
│       ├── frameUtama.java      # Halaman utama (menu)
│       ├── frameWarga.java
│       ├── frameKK.java
│       ├── frameKTP.java
│       ├── frameKKHubungan.java
│       ├── frameSKPA.java
│       └── frameSKPAHubungan.java
├── nbproject/                   # Konfigurasi project NetBeans
├── build.xml
└── manifest.mf
```

## Konfigurasi Database

Koneksi diatur di `src/crud/crud.java`:

```java
private String username = "root";
private String password = "";
private String urlDatabase = "jdbc:mysql://localhost:3306/masyarakat_2410010427";
```

Sesuaikan `username` dan `password` dengan konfigurasi MySQL di komputer Anda.

Buat database dengan nama `masyarakat_2410010427`, lalu buat enam tabel berikut. Nama kolom harus sama dengan yang dipakai di kode.

| Tabel | Kolom |
|---|---|
| `warga` | `Kd_Warga`, `No_KK`, `NIK`, `Nama`, `Tempat_Lahir`, `Tgl_Lahir`, `Jenis_Kelamin`, `Agama`, `Gol_Darah`, `Pekerjaan`, `Stat_Pernikahan`, `Alamat`, `Rt_Rw`, `Stat_Tmpt_Tinggal`, `Pendidikan`, `Nma_Ibu`, `NIK_Ibu`, `Alamat_Ibu`, `Nama_Ayah`, `NIK_Ayah`, `Alamat_Ayah` |
| `kartu_keluarga` | `No_KK`, `Kd_Warga`, `Tgl_Daftar`, `Stat_KK` |
| `kartu_tanda_penduduk` | `NIK`, `Kd_Warga`, `Tgl_Daftar`, `Tgl_Akhir`, `Stat_Ktp` |
| `kk_hubungan` | `Kd_KK_Hub`, `No_KK`, `Kd_Warga`, `Stat_Hub` |
| `skpa` | `No_Reg_SKPA`, `No_KK`, `Tgl_Daftar_SKPA`, `No_Tlp`, `Stat_KK`, `Stat_SKPA` |
| `skpa_hubungan` | `No_SKPA_Hub`, `No_Reg_SKPA`, `Kd_Warga` |

## Cara Menjalankan

### Prasyarat

- JDK (sesuai versi pada project, yaitu Java 25) atau sesuaikan di *Project Properties*
- Apache NetBeans
- MySQL Server (XAMPP/Laragon atau sejenisnya)
- MySQL Connector/J (file `.jar`)

### Langkah

1. **Clone repository**
   ```bash
   git clone https://github.com/norindahsr/masyarakat_2410010427.git
   ```
2. **Siapkan database**: jalankan MySQL, buat database `masyarakat_2410010427` dan tabel-tabelnya (lihat bagian *Konfigurasi Database*).
3. **Buka project** di NetBeans (*File > Open Project*).
4. **Tambahkan library MySQL Connector/J**: klik kanan *Libraries > Add JAR/Folder*, lalu pilih file `mysql-connector-j-*.jar` di komputer Anda. Path library pada `nbproject/project.properties` masih mengarah ke folder komputer pengembang, sehingga perlu diganti.
5. **Jalankan** project (`Run Project` / F6). Main class: `praktekpbo.Praktekpbo`.

## Catatan

- Folder `build/`, `dist/`, dan `nbproject/private/` diabaikan oleh Git (lihat `.gitignore`).
- Saat membuka form dan koneksi gagal, pesan error ditampilkan dalam dialog. Pastikan MySQL sudah berjalan.

## Penulis

**Nor Indah Sari**
NPM 2410010427 | Kelas 5E
GitHub: [norindahsr](https://github.com/norindahsr)
