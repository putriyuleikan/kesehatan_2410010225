# kesehatan_2410010225

Perangkat lunak desktop berbasis **Java Swing** dan **MySQL** untuk menunjang kegiatan operasional pada klinik maupun fasilitas layanan kesehatan. Sistem ini mencakup alur pencatatan administrasi pendaftaran pasien, jadwal poliklinik, rekam medis dokter, peresepan obat, pengelolaan inventaris farmasi, hingga penyelesaian transaksi kasir.

Proyek ini disusun untuk memenuhi tugas mata kuliah **Pemrograman Berorientasi Objek 2 (PBO 2)**.

---

## Data Diri

* **Nama Lengkap:** *Putri Ayu Lestari*
* **NPM:** `2410010225` 
* **Mata Kuliah:** Pemrograman Berorientasi Objek 2

---

## Lingkup Fungsionalitas

Aplikasi bertumpu pada satu jendela utama (`frameUtama`) yang menyediakan akses ke **12 modul pengelolaan data**. Seluruh modul telah dilengkapi operasi basis data standar (Simpan, Ubah, Hapus, serta pemuatan data ke dalam komponen `JTable`):

| No | Modul / Form | Cakupan Pengelolaan Data |
| :-: | :--- | :--- |
| 1 | **Manajemen User (`frameUser`)** | Pengaturan akun operator sistem beserta hak akses (*level* pengguna) |
| 2 | **Data Pasien (`framePasien`)** | Pendataan identitas induk pasien (NIK/KTP, nama, TTL, alamat, kontak, golongan darah, dan tanggal registrasi) |
| 3 | **Detail Kunjungan (`frameDetailPasien`)** | Pencatatan kunjungan berobat, pilihan poli, dokter pemeriksa, petugas farmasi/kasir, dan status pemeriksaan |
| 4 | **Data Pegawai (`framePegawai`)** | Pengelolaan biodata tenaga medis maupun staf administrasi klinik |
| 5 | **Data Poliklinik (`framePoli`)** | Pengaturan unit layanan poli beserta rentang jam operasional pelayanan |
| 6 | **Rekam Medis (`frameRekamMedis`)** | Dokumentasi riwayat pemeriksaan klinis, keluhan, serta catatan diagnosa dokter |
| 7 | **Resep Dokter (`frameResepDokter`)** | Penerbitan daftar resep obat bagi pasien berdasarkan hasil pemeriksaan |
| 8 | **Catatan Resep (`frameCatatan`)** | Pencatatan instruksi tambahan atau aturan khusus pemakaian obat pada resep |
| 9 | **Master Obat (`frameObat`)** | Pengelolaan katalog obat, takaran dosis, stok tersedia, harga jual, dan tanggal kedaluwarsa |
| 10 | **Penambahan Stok (`frameTambahObat`)** | Pencatatan riwayat masuknya pasokan stok obat baru ke gudang farmasi |
| 11 | **Transaksi Obat (`frameTransaksi`)** | Pengelolaan item obat yang diambil pasien sesuai kode resep dokter |
| 12 | **Detail Pembayaran (`frameDetailTransaksi`)** | Perhitungan total biaya obat, nominal pembayaran tunai, dan selisih kembalian |

### Mekanisme Penanganan & Validasi Data
* **Pencegahan Duplikasi Kunci Utama:** Pengecekan otomatis sebelum penyimpanan data baru agar tidak terjadi bentrok *Primary Key* (`id_pasien`, `id_obat`, `id_resep`, dsb.).
* **Konversi Input Kosong:** Kolom isian yang dibiarkan kosong otomatis ditangani menjadi nilai `NULL` atau *default* yang aman saat dieksekusi ke query SQL.
* **Notifikasi Eksepsi Database:** Penanganan error koneksi maupun kegagalan eksekusi query melalui dialog peringatan `JOptionPane` yang informatif.

---

## Susunan Berkas Proyek

```text
kesehatan_2410010225/
├── build/                            # Hasil kompilasi kelas Java (.class)
├── nbproject/                        # Konfigurasi proyek Apache NetBeans
├── src/
│   ├── CRUD/
│   │   └── CRUD.java                 # Kelas pusat koneksi JDBC & metode manipulasi SQL
│   ├── frame/                        # Kumpulan antarmuka grafis pengguna (JFrame)
│   │   ├── frameUtama.java
│   │   ├── frameUser.java
│   │   ├── framePasien.java
│   │   ├── frameDetailPasien.java
│   │   ├── framePegawai.java
│   │   ├── framePoli.java
│   │   ├── frameRekamMedis.java
│   │   ├── frameResepDokter.java
│   │   ├── frameCatatan.java
│   │   ├── frameObat.java
│   │   ├── frameTambahObat.java
│   │   ├── frameTransaksi.java
│   │   └── frameDetailTransaksi.java
│   └── kesehatan_2410010225/
│       └── kesehatan_2410010225.java # Titik masuk eksekusi program (Main Class)
├── build.xml                         # Skrip otomatisasi build Apache Ant
├── manifest.mf                       # Berkas manifest aplikasi Java
└── kesehatan_2410010225.sql          # Skema & data awal basis data MySQL
