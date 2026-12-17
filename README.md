# Ikigai Fitness — Fitness Center Management System

Aplikasi desktop **Java Swing** untuk manajemen operasional fitness center (**Ikigai Fitness**), terhubung secara real-time ke REST API VPS (`https://atsukoaditia.my.id/kuliah/kkp/gym`) dan mendukung mode database lokal (`MariaDB/MySQL`).

## Fitur Utama

- **Dashboard Real-Time**: 6 kartu ringkasan KPI (Pelanggan, Pelatih & Karyawan, Membership Aktif/H-7, Laba Bersih, Alat Gym, Stok Tipis & Presensi) + 3 tabel pantauan otomatis (Pengingat Membership H-7/Expired, Alert Alat Rusak & Stok Tipis, Pembayaran Terbaru).
- **Hak Akses Multi-Role**: `Admin`, `Kasir`, dan `Resepsionis` dengan menu sidebar accordion yang menyesuaikan role.
- **Master Data**: Data Member, Personal Trainer, Karyawan, Paket Membership, Data Kelas, Inventaris & Maintenance Alat Gym.
- **Transaksi & Operasional**: Pendaftaran Membership (Perpanjang & Freeze), Jadwal Kelas & Trainer (Cek Kuota Otomatis), Sesi Privat PT (`Pakai 1 Sesi`), Progres Tubuh & Hitung BMI, Presensi Pelanggan (Check-in Cepat), Presensi Karyawan, Billing / Pembayaran & Cetak Struk, POS Penjualan Produk & Stok, Pengeluaran Operasional.
- **12 Laporan Lengkap**: Pelanggan, Pelatih, Paket Keanggotaan, Transaksi Membership, Kelas Fitness, Jadwal Kelas, Presensi Karyawan, Presensi Pelanggan, Inventaris Alat Gym, Komisi Trainer, Data Pembayaran, dan Laporan Keuangan (Laba Rugi) — dilengkapi **Filter Periode**, **Pagination** (`10/20/50/100/Semua`), **Cetak**, dan **Export Excel (CSV)**.
- **Sistem & Bantuan**: Jam sistem real-time, Cek Koneksi Database, Backup Database (`.sql`), **Buku Panduan (Tutorial)** interaktif di dalam aplikasi, serta dokumentasi PDF di `src/gym/assets/Panduan_Pengguna_Ikigai_Fitness.pdf`.

## Akun Default

| Role | Username | Password |
|---|---|---|
| Admin | `admin` | `admin123` |
| Admin | `sri` | `sri123` |
| Kasir | `kasir` | `kasir123` |
| Resepsionis | `resepsionis` | `resep123` |

## Cara Menjalankan

1. Pastikan **Java (JRE/JDK 8+)** sudah terpasang.
2. Double-click **`jalankan.bat`** (atau jalankan `dist/Gym-koneksi-api-netbeans.jar`).
   - Untuk mode database lokal MySQL/MariaDB (`localhost:3306/db_gym`), tambahkan `-Dgym.mode=local`.
