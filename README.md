<div align="center">

<img src="src/gym/assets/logo_wordmark_transparent.png" alt="Ikigai Fitness Logo" width="340"/>

### **Fitness Center Management System**
*Live With Purpose — Sistem Administrasi & Operasional Gym Terintegrasi*

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-2C3E50?style=for-the-badge)
![Database](https://img.shields.io/badge/Database-MariaDB%20%2F%20MySQL-003545?style=for-the-badge&logo=mariadb&logoColor=white)
![API](https://img.shields.io/badge/Backend-REST%20API%20HTTPS-27AE60?style=for-the-badge)
![Windows](https://img.shields.io/badge/Release-Standalone%20.EXE-0078D6?style=for-the-badge&logo=windows&logoColor=white)

</div>

---

## Ringkasan Aplikasi

**Ikigai Fitness Management System** adalah aplikasi desktop berbasis **Java Swing** untuk mengelola seluruh operasional fitness center—mulai dari pendataan member, pendaftaran & perpanjangan paket membership, penjadwalan kelas, sesi privat Personal Trainer, kasir (billing & POS produk), presensi, inventaris alat gym, hingga laporan keuangan dan laba rugi.

Aplikasi mendukung **koneksi terpusat ke VPS REST API** (`https://atsukoaditia.my.id/kuliah/kkp/gym`) untuk penggunaan multi-komputer secara real-time, serta **mode database lokal (JDBC)** untuk pengembangan atau pengujian offline.

---

## Fitur Unggulan

| Kategori | Fitur & Kemampuan |
|---|---|
| **Dashboard Real-Time** | 6 Kartu KPI (Pelanggan, Pelatih & Karyawan, Membership Aktif/H-7, Laba Bersih, Alat Gym, Stok Tipis & Presensi) + 3 tabel pantauan otomatis (*Pengingat Expired H-7*, *Alert Alat & Stok*, *Pembayaran Terbaru*). |
| **Hak Akses (Multi-Role)** | Pembagian akses otomatis untuk **Admin**, **Kasir**, dan **Resepsionis** dengan sidebar accordion yang menyesuaikan role. |
| **Master Data** | Data Member, Personal Trainer, Karyawan, Paket Membership, Data Kelas, serta Inventaris & Log Maintenance Alat Gym. |
| **Transaksi & Operasional** | Pendaftaran Membership (*Perpanjang* & *Freeze*), Jadwal Kelas (*Cek Kuota Otomatis*), Sesi Privat PT (*Pakai 1 Sesi*), Progres Tubuh (*Hitung BMI*), Presensi Pelanggan (*Check-in Cepat*), Presensi Karyawan, Billing (*Cetak Struk*), POS Penjualan Produk (*Potong Stok Otomatis*), dan Pengeluaran Operasional. |
| **12 Laporan Lengkap** | Dilengkapi **Filter Periode** (*Semua, Hari Ini, 7 Hari, 1 Bulan, Tahun Ini, Custom*), **Pagination** (`10/20/50/100/Semua`), **Cetak**, dan **Export Excel (CSV)**. |
| **Sistem & Bantuan** | Jam sistem real-time, Cek Koneksi Database, Backup Database (`.sql`), serta **Buku Panduan Interaktif** & dokumen PDF di `src/gym/assets/Panduan_Pengguna_Ikigai_Fitness.pdf`. |

<details>
<summary><b>Lihat Daftar Lengkap 12 Laporan</b></summary>

1. Laporan Data Pelanggan (Member)
2. Laporan Data Pelatih (Personal Trainer)
3. Laporan Paket Keanggotaan (Membership)
4. Laporan Transaksi Membership
5. Laporan Data Kelas Fitness
6. Laporan Data Jadwal Kelas
7. Laporan Data Presensi Karyawan
8. Laporan Data Presensi Pelanggan
9. Laporan Inventaris & Kondisi Alat Gym
10. Laporan Komisi Personal Trainer
11. Laporan Data Pembayaran (Billing)
12. Laporan Keuangan (Laba Rugi)

</details>

---

## Arsitektur Sistem

```mermaid
flowchart LR
    A["Desktop App (IkigaiFitness.exe)"] -->|HTTPS JSON| B["VPS REST API (atsukoaditia.my.id/kuliah/kkp/gym)"]
    B -->|PDO| C[("MySQL / MariaDB (db_gym)")]
    A -.->|"Mode Lokal (-Dgym.mode=local)"| D[("Local MySQL / XAMPP")]
```

---

## Akun Default (Testing & Operasional)

| Role | Username | Password | Hak Akses |
|---|---|---|---|
| **Admin** | `admin` | `admin123` | Akses penuh seluruh menu, Manajemen User, dan Backup Database |
| **Admin** | `sri` | `sri123` | Akses penuh seluruh menu |
| **Kasir** | `kasir` | `kasir123` | Dashboard, Billing, POS Produk, Pengeluaran, Laporan Pembayaran & Keuangan |
| **Resepsionis** | `resepsionis` | `resep123` | Dashboard, Member, Trainer, Kelas, Alat, Pendaftaran, Jadwal, Sesi PT, Progres, Presensi |

---

## Cara Menjalankan

### Untuk Client / Pengguna Akhir (Standalone `.exe`)
1. Extract folder `dist/` yang sudah dibundel bersama `jre/`.
2. Double-click **`IkigaiFitness.exe`** (tidak perlu install Java atau XAMPP).

### Untuk Developer (NetBeans / CLI)
```bat
:: Mode default (terhubung ke VPS API)
java -cp "build/classes;lib/mariadb-java-client-3.3.3.jar" gym.form.FormLogin

:: Mode database lokal (MySQL/XAMPP localhost:3306/db_gym)
java -Dgym.mode=local -cp "build/classes;lib/mariadb-java-client-3.3.3.jar" gym.form.FormLogin
```

---

<div align="center">

**Ikigai Fitness** — *Live With Purpose*  
Dokumentasi lengkap pengguna tersedia di [`src/gym/assets/Panduan_Pengguna_Ikigai_Fitness.pdf`](src/gym/assets/Panduan_Pengguna_Ikigai_Fitness.pdf)

</div>
