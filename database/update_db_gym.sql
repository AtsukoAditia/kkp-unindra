-- ================================================
-- MIGRASI & UPDATE DATABASE (AMAN DI-IMPORT ULANG)
-- Tidak menghapus data lama & tidak bentrok
-- ================================================

CREATE DATABASE IF NOT EXISTS db_gym;
USE db_gym;

-- 1. Tambah kolom role pada tabel admin jika belum ada
ALTER TABLE admin
    ADD COLUMN IF NOT EXISTS role ENUM('Admin', 'Kasir', 'Resepsionis') NOT NULL DEFAULT 'Admin';

-- 2. Tambah opsi 'Freeze' pada status pendaftaran_membership
ALTER TABLE pendaftaran_membership
    MODIFY COLUMN status ENUM('Aktif', 'Expired', 'Freeze') NOT NULL DEFAULT 'Aktif';

-- 3. Tambah user role Kasir & Resepsionis (tanpa menimpa user yang sudah ada)
INSERT IGNORE INTO admin (id_admin, nama, username, password, role) VALUES
('ADM001', 'Administrator', 'admin', 'admin123', 'Admin'),
('ADM002', 'Sri Wahyuni', 'sri', 'sri123', 'Admin'),
('ADM003', 'Nisa Rahmawati', 'kasir', 'kasir123', 'Kasir'),
('ADM004', 'Dimas Pratama', 'resepsionis', 'resep123', 'Resepsionis');

-- 4. Tabel Karyawan & Presensi
CREATE TABLE IF NOT EXISTS karyawan (
    id_karyawan VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jabatan VARCHAR(100) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    status ENUM('Aktif', 'Tidak Aktif') NOT NULL DEFAULT 'Aktif'
);

CREATE TABLE IF NOT EXISTS presensi_karyawan (
    id_presensi VARCHAR(10) PRIMARY KEY,
    id_karyawan VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    jam_masuk VARCHAR(10) NOT NULL,
    jam_keluar VARCHAR(10) NOT NULL,
    status_kehadiran ENUM('Hadir', 'Izin', 'Sakit', 'Alpha') NOT NULL DEFAULT 'Hadir',
    keterangan VARCHAR(255),
    FOREIGN KEY (id_karyawan) REFERENCES karyawan(id_karyawan)
);

CREATE TABLE IF NOT EXISTS presensi_pelanggan (
    id_presensi VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    id_kelas VARCHAR(10),
    tanggal DATE NOT NULL,
    jam_checkin VARCHAR(10) NOT NULL,
    jam_checkout VARCHAR(10) NOT NULL,
    status_kehadiran ENUM('Hadir', 'Izin', 'Tidak Hadir') NOT NULL DEFAULT 'Hadir',
    keterangan VARCHAR(255),
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_kelas) REFERENCES kelas(id_kelas)
);

-- 5. Tabel Progres Tubuh Member
CREATE TABLE IF NOT EXISTS progres_member (
    id_progres VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    berat_badan DECIMAL(5,2) NOT NULL,
    tinggi_badan DECIMAL(5,2) NOT NULL,
    bmi DECIMAL(5,2) NOT NULL,
    lemak_tubuh DECIMAL(5,2) DEFAULT 0,
    catatan VARCHAR(255),
    FOREIGN KEY (id_member) REFERENCES member(id_member)
);

-- 6. Tabel Sesi Privat Personal Trainer (PT)
CREATE TABLE IF NOT EXISTS sesi_pt (
    id_sesi VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    id_trainer VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    jam VARCHAR(20) NOT NULL,
    jumlah_sesi INT NOT NULL DEFAULT 1,
    sisa_sesi INT NOT NULL DEFAULT 1,
    status ENUM('Aktif', 'Selesai', 'Batal') NOT NULL DEFAULT 'Aktif',
    catatan VARCHAR(255),
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_trainer) REFERENCES personal_trainer(id_trainer)
);

-- 7. Tabel Produk & Penjualan (POS)
CREATE TABLE IF NOT EXISTS produk (
    id_produk VARCHAR(10) PRIMARY KEY,
    nama_produk VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    harga INT NOT NULL,
    stok INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS penjualan_produk (
    id_penjualan VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10),
    id_produk VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    qty INT NOT NULL,
    total_harga INT NOT NULL,
    metode_bayar ENUM('Cash', 'Transfer', 'E-Wallet') NOT NULL DEFAULT 'Cash',
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_produk) REFERENCES produk(id_produk)
);

-- 8. Tabel Pengeluaran Operasional
CREATE TABLE IF NOT EXISTS pengeluaran (
    id_pengeluaran VARCHAR(10) PRIMARY KEY,
    tanggal DATE NOT NULL,
    kategori VARCHAR(60) NOT NULL,
    deskripsi VARCHAR(255) NOT NULL,
    jumlah INT NOT NULL
);

-- 9. Tabel Alat Gym & Maintenance
CREATE TABLE IF NOT EXISTS alat_gym (
    id_alat VARCHAR(10) PRIMARY KEY,
    nama_alat VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    kondisi ENUM('Baik', 'Perlu Servis', 'Rusak') NOT NULL DEFAULT 'Baik',
    tanggal_beli DATE NOT NULL,
    catatan VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS maintenance_alat (
    id_maintenance VARCHAR(10) PRIMARY KEY,
    id_alat VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    tindakan VARCHAR(255) NOT NULL,
    biaya INT NOT NULL DEFAULT 0,
    teknisi VARCHAR(100) NOT NULL,
    status ENUM('Selesai', 'Dalam Proses') NOT NULL DEFAULT 'Selesai',
    FOREIGN KEY (id_alat) REFERENCES alat_gym(id_alat)
);

-- 10. Data Sample (INSERT IGNORE: aman jika sudah ada)
INSERT IGNORE INTO karyawan VALUES ('KRY001', 'Sri Wahyuni', 'Admin Operasional', '081400000001', 'sri.wahyuni@ikigaifitness.com', 'Aktif');
INSERT IGNORE INTO karyawan VALUES ('KRY002', 'Dimas Pratama', 'Resepsionis', '081400000002', 'dimas.p@ikigaifitness.com', 'Aktif');
INSERT IGNORE INTO karyawan VALUES ('KRY003', 'Nisa Rahmawati', 'Kasir & Billing', '081400000003', 'nisa.r@ikigaifitness.com', 'Aktif');
INSERT IGNORE INTO karyawan VALUES ('KRY004', 'Budi Santoso', 'Maintenance Alat', '081400000004', 'budi.s@ikigaifitness.com', 'Aktif');
INSERT IGNORE INTO karyawan VALUES ('KRY005', 'Tari Lestari', 'Customer Service', '081400000005', 'tari.l@ikigaifitness.com', 'Aktif');

INSERT IGNORE INTO presensi_karyawan VALUES ('PKR001', 'KRY001', '2026-12-15', '07:55', '17:05', 'Hadir', 'Shift Pagi');
INSERT IGNORE INTO presensi_karyawan VALUES ('PKR002', 'KRY002', '2026-12-15', '08:00', '17:00', 'Hadir', 'Front Desk');
INSERT IGNORE INTO presensi_karyawan VALUES ('PKR004', 'KRY004', '2026-12-16', '-', '-', 'Izin', 'Urusan Keluarga');

INSERT IGNORE INTO presensi_pelanggan VALUES ('PPL001', 'MBR001', 'KLS001', '2026-12-15', '07:50', '09:15', 'Hadir', 'Ikut kelas Zumba');
INSERT IGNORE INTO presensi_pelanggan VALUES ('PPL002', 'MBR002', 'KLS003', '2026-12-16', '09:50', '11:10', 'Hadir', 'Ikut kelas Yoga');
INSERT IGNORE INTO presensi_pelanggan VALUES ('PPL004', 'MBR004', NULL, '2026-12-17', '18:00', '19:30', 'Hadir', 'Latihan mandiri');

INSERT IGNORE INTO progres_member VALUES ('PRG001', 'MBR001', '2026-11-01', 78.5, 173.0, 26.23, 21.5, 'Target turun ke 73 kg');
INSERT IGNORE INTO progres_member VALUES ('PRG002', 'MBR001', '2026-12-01', 75.2, 173.0, 25.13, 19.8, 'Progress bagus, lanjut cardio');
INSERT IGNORE INTO progres_member VALUES ('PRG003', 'MBR002', '2026-12-05', 56.0, 162.0, 21.34, 22.0, 'Fokus toning & yoga');

INSERT IGNORE INTO sesi_pt VALUES ('SPT001', 'MBR001', 'TR001', '2026-12-15', '18:00 - 19:00', 8, 5, 'Aktif', 'Program hypertrophy');
INSERT IGNORE INTO sesi_pt VALUES ('SPT002', 'MBR002', 'TR002', '2026-12-16', '10:00 - 11:00', 4, 2, 'Aktif', 'Core & fleksibilitas');
INSERT IGNORE INTO sesi_pt VALUES ('SPT003', 'MBR006', 'TR003', '2026-12-17', '07:00 - 08:00', 6, 0, 'Selesai', 'HIIT 6 sesi tuntas');

INSERT IGNORE INTO produk VALUES ('PRD001', 'Air Mineral 600ml', 'Minuman', 6000, 48);
INSERT IGNORE INTO produk VALUES ('PRD002', 'Isotonik Sport Drink', 'Minuman', 12000, 24);
INSERT IGNORE INTO produk VALUES ('PRD003', 'Whey Protein Sachet', 'Suplemen', 35000, 15);
INSERT IGNORE INTO produk VALUES ('PRD004', 'Handuk Gym Ikigai', 'Merchandise', 65000, 4);
INSERT IGNORE INTO produk VALUES ('PRD005', 'Kaos Ikigai Fitness', 'Merchandise', 120000, 3);

INSERT IGNORE INTO penjualan_produk VALUES ('PJL001', 'MBR001', 'PRD003', '2026-12-15', 2, 70000, 'E-Wallet');
INSERT IGNORE INTO penjualan_produk VALUES ('PJL002', 'MBR002', 'PRD001', '2026-12-16', 2, 12000, 'Cash');
INSERT IGNORE INTO penjualan_produk VALUES ('PJL003', NULL, 'PRD004', '2026-12-17', 1, 65000, 'Transfer');

INSERT IGNORE INTO pengeluaran VALUES ('PGL001', '2026-12-01', 'Utilitas', 'Tagihan Listrik & Air Desember', 2850000);
INSERT IGNORE INTO pengeluaran VALUES ('PGL002', '2026-12-05', 'Gaji & Komisi', 'Gaji Staff & Komisi Trainer', 8500000);
INSERT IGNORE INTO pengeluaran VALUES ('PGL003', '2026-12-10', 'Maintenance', 'Servis Treadmill & Kabel Lat Pulldown', 450000);

INSERT IGNORE INTO alat_gym VALUES ('ALT001', 'Treadmill Commercial X1', 'Cardio', 'Baik', '2024-06-15', 'Unit #1 Lobby Cardio');
INSERT IGNORE INTO alat_gym VALUES ('ALT002', 'Treadmill Commercial X2', 'Cardio', 'Perlu Servis', '2024-06-15', 'Belt agak bunyi saat kecepatan tinggi');
INSERT IGNORE INTO alat_gym VALUES ('ALT003', 'Smith Machine Pro', 'Strength', 'Baik', '2024-08-10', 'Area Free Weight');
INSERT IGNORE INTO alat_gym VALUES ('ALT004', 'Cable Crossover Dual', 'Strength', 'Baik', '2024-08-10', 'Area Free Weight');
INSERT IGNORE INTO alat_gym VALUES ('ALT005', 'Spinning Bike S3', 'Cardio', 'Rusak', '2023-11-20', 'Pedal kiri patah, tunggu sparepart');

INSERT IGNORE INTO maintenance_alat VALUES ('MNT001', 'ALT001', '2026-12-01', 'Pelumasan belt & kalibrasi', 150000, 'Budi Santoso', 'Selesai');
INSERT IGNORE INTO maintenance_alat VALUES ('MNT002', 'ALT002', '2026-12-10', 'Pengecekan motor & belt', 300000, 'Budi Santoso', 'Dalam Proses');
