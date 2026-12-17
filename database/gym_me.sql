-- ================================================
-- DATABASE APLIKASI MANAJEMEN FITNESS CENTER
-- Nama Aplikasi: Ikigai Fitness
-- ================================================

CREATE DATABASE IF NOT EXISTS db_gym;
USE db_gym;

-- ================================================
-- TABEL ADMIN (untuk login)
-- ================================================
CREATE TABLE admin (
    id_admin VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('Admin', 'Kasir', 'Resepsionis') NOT NULL DEFAULT 'Admin'
);

-- ================================================
-- TABEL MEMBER
-- ================================================
CREATE TABLE member (
    id_member VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jenis_kelamin ENUM('Laki-laki', 'Perempuan') NOT NULL,
    tempat_lahir VARCHAR(100) NOT NULL,
    tanggal_lahir DATE NOT NULL,
    alamat VARCHAR(255) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    tanggal_daftar DATE NOT NULL
);

-- ================================================
-- TABEL PERSONAL TRAINER
-- ================================================
CREATE TABLE personal_trainer (
    id_trainer VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    spesialisasi VARCHAR(100) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    status ENUM('Aktif', 'Tidak Aktif') NOT NULL DEFAULT 'Aktif'
);

-- ================================================
-- TABEL PAKET MEMBERSHIP
-- ================================================
CREATE TABLE paket_membership (
    id_paket VARCHAR(10) PRIMARY KEY,
    nama_paket VARCHAR(100) NOT NULL,
    durasi_bulan INT NOT NULL,
    harga INT NOT NULL,
    fasilitas VARCHAR(255) NOT NULL
);

-- ================================================
-- TABEL KELAS
-- ================================================
CREATE TABLE kelas (
    id_kelas VARCHAR(10) PRIMARY KEY,
    nama_kelas VARCHAR(100) NOT NULL,
    deskripsi VARCHAR(255) NOT NULL,
    kapasitas INT NOT NULL DEFAULT 20
);

-- ================================================
-- TABEL PENDAFTARAN MEMBERSHIP
-- ================================================
CREATE TABLE pendaftaran_membership (
    id_pendaftaran VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    id_paket VARCHAR(10) NOT NULL,
    tanggal_daftar DATE NOT NULL,
    tanggal_expired DATE NOT NULL,
    status ENUM('Aktif', 'Expired', 'Freeze') NOT NULL DEFAULT 'Aktif',
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_paket) REFERENCES paket_membership(id_paket)
);

-- ================================================
-- TABEL JADWAL KELAS & TRAINER
-- ================================================
CREATE TABLE jadwal_kelas (
    id_jadwal VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    id_kelas VARCHAR(10) NOT NULL,
    id_trainer VARCHAR(10) NOT NULL,
    hari VARCHAR(20) NOT NULL,
    jam VARCHAR(20) NOT NULL,
    tanggal DATE NOT NULL,
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_kelas) REFERENCES kelas(id_kelas),
    FOREIGN KEY (id_trainer) REFERENCES personal_trainer(id_trainer)
);

-- ================================================
-- TABEL KARYAWAN
-- ================================================
CREATE TABLE karyawan (
    id_karyawan VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jabatan VARCHAR(100) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    status ENUM('Aktif', 'Tidak Aktif') NOT NULL DEFAULT 'Aktif'
);

-- ================================================
-- TABEL PRESENSI KARYAWAN
-- ================================================
CREATE TABLE presensi_karyawan (
    id_presensi VARCHAR(10) PRIMARY KEY,
    id_karyawan VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    jam_masuk VARCHAR(10) NOT NULL,
    jam_keluar VARCHAR(10) NOT NULL,
    status_kehadiran ENUM('Hadir', 'Izin', 'Sakit', 'Alpha') NOT NULL DEFAULT 'Hadir',
    keterangan VARCHAR(255),
    FOREIGN KEY (id_karyawan) REFERENCES karyawan(id_karyawan)
);

-- ================================================
-- TABEL PRESENSI PELANGGAN (MEMBER)
-- ================================================
CREATE TABLE presensi_pelanggan (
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

-- ================================================
-- TABEL BILLING / PEMBAYARAN
-- ================================================
CREATE TABLE billing (
    id_billing VARCHAR(10) PRIMARY KEY,
    id_member VARCHAR(10) NOT NULL,
    id_paket VARCHAR(10) NOT NULL,
    id_trainer VARCHAR(10),
    tanggal_bayar DATE NOT NULL,
    jumlah_bayar INT NOT NULL,
    metode_bayar ENUM('Cash', 'Transfer', 'E-Wallet') NOT NULL DEFAULT 'Cash',
    status_bayar ENUM('Lunas', 'Belum Lunas') NOT NULL DEFAULT 'Belum Lunas',
    FOREIGN KEY (id_member) REFERENCES member(id_member),
    FOREIGN KEY (id_paket) REFERENCES paket_membership(id_paket),
    FOREIGN KEY (id_trainer) REFERENCES personal_trainer(id_trainer)
);

-- ================================================
-- TABEL KARYAWAN
-- ================================================
CREATE TABLE karyawan (
    id_karyawan VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jabatan VARCHAR(100) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    status ENUM('Aktif', 'Tidak Aktif') NOT NULL DEFAULT 'Aktif'
);

-- ================================================
-- TABEL PRESENSI KARYAWAN
-- ================================================
CREATE TABLE presensi_karyawan (
    id_presensi VARCHAR(10) PRIMARY KEY,
    id_karyawan VARCHAR(10) NOT NULL,
    tanggal DATE NOT NULL,
    jam_masuk VARCHAR(10) NOT NULL,
    jam_keluar VARCHAR(10) NOT NULL,
    status_kehadiran ENUM('Hadir', 'Izin', 'Sakit', 'Alpha') NOT NULL DEFAULT 'Hadir',
    keterangan VARCHAR(255),
    FOREIGN KEY (id_karyawan) REFERENCES karyawan(id_karyawan)
);

-- ================================================
-- TABEL PRESENSI PELANGGAN (MEMBER)
-- ================================================
CREATE TABLE presensi_pelanggan (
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

-- ================================================
-- DATA ADMIN DEFAULT
-- ================================================
INSERT INTO admin VALUES ('ADM001', 'Administrator', 'admin', 'admin123', 'Admin');
INSERT INTO admin VALUES ('ADM002', 'Sri Wahyuni', 'sri', 'sri123', 'Admin');
INSERT INTO admin VALUES ('ADM003', 'Nisa Rahmawati', 'kasir', 'kasir123', 'Kasir');
INSERT INTO admin VALUES ('ADM004', 'Dimas Pratama', 'resepsionis', 'resep123', 'Resepsionis');

-- ================================================
-- DATA PERSONAL TRAINER
-- ================================================
INSERT INTO personal_trainer VALUES ('TR001', 'Reza Firmansyah', 'Weight Training', '081300000001', 'reza@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR002', 'Dinda Pratiwi', 'Yoga & Pilates', '081300000002', 'dinda@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR003', 'Bagus Setiawan', 'Cardio & HIIT', '081300000003', 'bagus@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR004', 'Sari Melati', 'Zumba & Aerobic', '081300000004', 'sari@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR005', 'Andi Prasetyo', 'Muay Thai & Boxing', '081300000005', 'andi@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR006', 'Rina Susanti', 'CrossFit', '081300000006', 'rina@ikigaifitness.com', 'Aktif');
INSERT INTO personal_trainer VALUES ('TR007', 'Fajar Nugroho', 'Bodybuilding', '081300000007', 'fajar@ikigaifitness.com', 'Tidak Aktif');

-- ================================================
-- DATA PAKET MEMBERSHIP
-- ================================================
INSERT INTO paket_membership VALUES ('PKT001', 'Basic Monthly', 1, 250000, 'Akses gym area, Locker');
INSERT INTO paket_membership VALUES ('PKT002', 'Silver 3 Bulan', 3, 650000, 'Akses gym area, Locker, Handuk');
INSERT INTO paket_membership VALUES ('PKT003', 'Gold 6 Bulan', 6, 1200000, 'Akses gym area, Locker, Handuk, 2x Kelas/minggu');
INSERT INTO paket_membership VALUES ('PKT004', 'Platinum 12 Bulan', 12, 2000000, 'Full akses, Personal Trainer 4x/bulan, Semua kelas');
INSERT INTO paket_membership VALUES ('PKT005', 'Student Monthly', 1, 150000, 'Akses gym area (khusus mahasiswa)');

-- ================================================
-- DATA KELAS
-- ================================================
INSERT INTO kelas VALUES ('KLS001', 'Zumba', 'Kelas dansa aerobik dengan musik latin', 25);
INSERT INTO kelas VALUES ('KLS002', 'Muay Thai', 'Kelas bela diri Thai Boxing', 15);
INSERT INTO kelas VALUES ('KLS003', 'Yoga', 'Kelas yoga untuk kelenturan dan relaksasi', 20);
INSERT INTO kelas VALUES ('KLS004', 'HIIT', 'High Intensity Interval Training', 20);
INSERT INTO kelas VALUES ('KLS005', 'Body Combat', 'Kelas kombinasi gerakan bela diri', 25);
INSERT INTO kelas VALUES ('KLS006', 'Pilates', 'Latihan kekuatan otot inti dan postur', 15);
INSERT INTO kelas VALUES ('KLS007', 'Spinning', 'Kelas sepeda statis intensitas tinggi', 20);
INSERT INTO kelas VALUES ('KLS008', 'CrossFit', 'Latihan fungsional intensitas tinggi', 15);

-- ================================================
-- DATA 20 MEMBER
-- ================================================
INSERT INTO member VALUES ('MBR001', 'Ahmad Fauzi', 'Laki-laki', 'Jakarta', '1998-05-10', 'Jl. Merpati No. 10, Jakarta Selatan', '081200000001', 'ahmad.fauzi@email.com', '2025-01-05');
INSERT INTO member VALUES ('MBR002', 'Bella Permata', 'Perempuan', 'Depok', '2000-08-22', 'Jl. Kenanga No. 5, Depok', '081200000002', 'bella.permata@email.com', '2025-01-10');
INSERT INTO member VALUES ('MBR003', 'Chandra Wijaya', 'Laki-laki', 'Bogor', '1997-03-15', 'Jl. Melati No. 8, Bogor', '081200000003', 'chandra.w@email.com', '2025-01-15');
INSERT INTO member VALUES ('MBR004', 'Dian Safitri', 'Perempuan', 'Tangerang', '2001-11-30', 'Jl. Mawar No. 12, Tangerang', '081200000004', 'dian.safitri@email.com', '2025-01-20');
INSERT INTO member VALUES ('MBR005', 'Eko Prasetyo', 'Laki-laki', 'Bekasi', '1999-07-18', 'Jl. Anggrek No. 3, Bekasi', '081200000005', 'eko.prasetyo@email.com', '2025-02-01');
INSERT INTO member VALUES ('MBR006', 'Fitri Handayani', 'Perempuan', 'Jakarta', '2000-02-14', 'Jl. Dahlia No. 7, Jakarta Timur', '081200000006', 'fitri.h@email.com', '2025-02-05');
INSERT INTO member VALUES ('MBR007', 'Gilang Ramadhan', 'Laki-laki', 'Depok', '1998-12-25', 'Jl. Flamboyan No. 15, Depok', '081200000007', 'gilang.r@email.com', '2025-02-10');
INSERT INTO member VALUES ('MBR008', 'Hana Aulia', 'Perempuan', 'Bogor', '2001-06-08', 'Jl. Cempaka No. 20, Bogor', '081200000008', 'hana.aulia@email.com', '2025-02-15');
INSERT INTO member VALUES ('MBR009', 'Irfan Hakim', 'Laki-laki', 'Jakarta', '1996-09-12', 'Jl. Teratai No. 9, Jakarta Barat', '081200000009', 'irfan.h@email.com', '2025-02-20');
INSERT INTO member VALUES ('MBR010', 'Jessica Tanujaya', 'Perempuan', 'Tangerang', '2000-04-03', 'Jl. Bougenville No. 11, Tangerang', '081200000010', 'jessica.t@email.com', '2025-03-01');
INSERT INTO member VALUES ('MBR011', 'Kevin Sanjaya', 'Laki-laki', 'Bekasi', '1997-01-28', 'Jl. Kamboja No. 6, Bekasi', '081200000011', 'kevin.s@email.com', '2025-03-05');
INSERT INTO member VALUES ('MBR012', 'Lina Marlina', 'Perempuan', 'Jakarta', '1999-10-17', 'Jl. Seroja No. 14, Jakarta Utara', '081200000012', 'lina.m@email.com', '2025-03-10');
INSERT INTO member VALUES ('MBR013', 'Muhammad Rizky', 'Laki-laki', 'Depok', '2001-05-22', 'Jl. Tulip No. 18, Depok', '081200000013', 'rizky.m@email.com', '2025-03-15');
INSERT INTO member VALUES ('MBR014', 'Nadia Putri', 'Perempuan', 'Bogor', '2000-07-09', 'Jl. Aster No. 4, Bogor', '081200000014', 'nadia.p@email.com', '2025-03-20');
INSERT INTO member VALUES ('MBR015', 'Oscar Lawalata', 'Laki-laki', 'Jakarta', '1998-08-14', 'Jl. Lavender No. 22, Jakarta Selatan', '081200000015', 'oscar.l@email.com', '2025-04-01');
INSERT INTO member VALUES ('MBR016', 'Putri Anggraini', 'Perempuan', 'Tangerang', '2001-12-01', 'Jl. Sakura No. 8, Tangerang Selatan', '081200000016', 'putri.a@email.com', '2025-04-05');
INSERT INTO member VALUES ('MBR017', 'Rafi Aditya', 'Laki-laki', 'Bekasi', '1999-03-27', 'Jl. Orchid No. 16, Bekasi', '081200000017', 'rafi.a@email.com', '2025-04-10');
INSERT INTO member VALUES ('MBR018', 'Sarah Amelia', 'Perempuan', 'Jakarta', '2000-09-05', 'Jl. Lotus No. 13, Jakarta Pusat', '081200000018', 'sarah.a@email.com', '2025-04-15');
INSERT INTO member VALUES ('MBR019', 'Taufik Hidayat', 'Laki-laki', 'Depok', '1997-06-20', 'Jl. Jasmine No. 10, Depok', '081200000019', 'taufik.h@email.com', '2025-04-20');
INSERT INTO member VALUES ('MBR020', 'Umi Kalsum', 'Perempuan', 'Bogor', '2001-02-11', 'Jl. Lily No. 5, Bogor', '081200000020', 'umi.k@email.com', '2025-05-01');

-- ================================================
-- DATA PENDAFTARAN MEMBERSHIP
-- ================================================
INSERT INTO pendaftaran_membership VALUES ('REG001', 'MBR001', 'PKT004', '2025-01-05', '2026-01-05', 'Aktif');
INSERT INTO pendaftaran_membership VALUES ('REG002', 'MBR002', 'PKT003', '2025-01-10', '2025-07-10', 'Aktif');
INSERT INTO pendaftaran_membership VALUES ('REG003', 'MBR003', 'PKT002', '2025-01-15', '2025-04-15', 'Expired');
INSERT INTO pendaftaran_membership VALUES ('REG004', 'MBR004', 'PKT005', '2025-01-20', '2025-02-20', 'Expired');
INSERT INTO pendaftaran_membership VALUES ('REG005', 'MBR005', 'PKT001', '2025-02-01', '2025-03-01', 'Expired');
INSERT INTO pendaftaran_membership VALUES ('REG006', 'MBR006', 'PKT004', '2025-12-20', '2026-12-20', 'Aktif');
INSERT INTO pendaftaran_membership VALUES ('REG007', 'MBR007', 'PKT003', '2026-06-22', '2026-12-22', 'Aktif');
INSERT INTO pendaftaran_membership VALUES ('REG008', 'MBR008', 'PKT002', '2026-09-25', '2026-12-25', 'Aktif');

-- ================================================
-- DATA JADWAL KELAS & TRAINER
-- ================================================
INSERT INTO jadwal_kelas VALUES ('JDW001', 'MBR001', 'KLS001', 'TR004', 'Senin', '08:00 - 09:00', '2025-09-01');
INSERT INTO jadwal_kelas VALUES ('JDW002', 'MBR002', 'KLS003', 'TR002', 'Selasa', '10:00 - 11:00', '2025-09-02');
INSERT INTO jadwal_kelas VALUES ('JDW003', 'MBR003', 'KLS002', 'TR005', 'Rabu', '16:00 - 17:00', '2025-09-03');
INSERT INTO jadwal_kelas VALUES ('JDW004', 'MBR006', 'KLS004', 'TR003', 'Kamis', '07:00 - 08:00', '2025-09-04');
INSERT INTO jadwal_kelas VALUES ('JDW005', 'MBR007', 'KLS008', 'TR006', 'Jumat', '17:00 - 18:00', '2025-09-05');
INSERT INTO jadwal_kelas VALUES ('JDW006', 'MBR001', 'KLS005', 'TR005', 'Sabtu', '09:00 - 10:00', '2025-09-06');

-- ================================================
-- DATA BILLING / PEMBAYARAN
-- ================================================
INSERT INTO billing VALUES ('BIL001', 'MBR001', 'PKT004', 'TR001', '2025-01-05', 2000000, 'Transfer', 'Lunas');
INSERT INTO billing VALUES ('BIL002', 'MBR002', 'PKT003', NULL, '2025-01-10', 1200000, 'Cash', 'Lunas');
INSERT INTO billing VALUES ('BIL003', 'MBR003', 'PKT002', NULL, '2025-01-15', 650000, 'E-Wallet', 'Lunas');
INSERT INTO billing VALUES ('BIL004', 'MBR004', 'PKT005', NULL, '2025-01-20', 150000, 'Cash', 'Lunas');
INSERT INTO billing VALUES ('BIL005', 'MBR005', 'PKT001', NULL, '2025-02-01', 250000, 'Transfer', 'Belum Lunas');
INSERT INTO billing VALUES ('BIL006', 'MBR006', 'PKT004', 'TR003', '2025-02-05', 2000000, 'E-Wallet', 'Lunas');
INSERT INTO billing VALUES ('BIL007', 'MBR007', 'PKT003', NULL, '2025-02-10', 1200000, 'Cash', 'Belum Lunas');
INSERT INTO billing VALUES ('BIL008', 'MBR008', 'PKT002', NULL, '2025-02-15', 650000, 'Transfer', 'Lunas');

-- ================================================
-- DATA KARYAWAN
-- ================================================
INSERT INTO karyawan VALUES ('KRY001', 'Sri Wahyuni', 'Admin Operasional', '081400000001', 'sri.wahyuni@ikigaifitness.com', 'Aktif');
INSERT INTO karyawan VALUES ('KRY002', 'Dimas Pratama', 'Resepsionis', '081400000002', 'dimas.p@ikigaifitness.com', 'Aktif');
INSERT INTO karyawan VALUES ('KRY003', 'Nisa Rahmawati', 'Kasir & Billing', '081400000003', 'nisa.r@ikigaifitness.com', 'Aktif');
INSERT INTO karyawan VALUES ('KRY004', 'Budi Santoso', 'Maintenance Alat', '081400000004', 'budi.s@ikigaifitness.com', 'Aktif');
INSERT INTO karyawan VALUES ('KRY005', 'Tari Lestari', 'Customer Service', '081400000005', 'tari.l@ikigaifitness.com', 'Aktif');
INSERT INTO karyawan VALUES ('KRY006', 'Hendra Wijaya', 'Staff Kebersihan', '081400000006', 'hendra.w@ikigaifitness.com', 'Tidak Aktif');

-- ================================================
-- DATA PRESENSI KARYAWAN
-- ================================================
INSERT INTO presensi_karyawan VALUES ('PKR001', 'KRY001', '2025-09-01', '07:55', '17:05', 'Hadir', 'Shift Pagi');
INSERT INTO presensi_karyawan VALUES ('PKR002', 'KRY002', '2025-09-01', '08:00', '17:00', 'Hadir', 'Front Desk');
INSERT INTO presensi_karyawan VALUES ('PKR003', 'KRY003', '2025-09-01', '08:05', '17:10', 'Hadir', 'Shift Pagi');
INSERT INTO presensi_karyawan VALUES ('PKR004', 'KRY004', '2025-09-01', '-', '-', 'Izin', 'Urusan Keluarga');
INSERT INTO presensi_karyawan VALUES ('PKR005', 'KRY005', '2025-09-01', '09:00', '18:00', 'Hadir', 'Shift Siang');
INSERT INTO presensi_karyawan VALUES ('PKR006', 'KRY001', '2025-09-02', '07:50', '17:00', 'Hadir', 'Shift Pagi');
INSERT INTO presensi_karyawan VALUES ('PKR007', 'KRY002', '2025-09-02', '-', '-', 'Sakit', 'Surat Dokter');
INSERT INTO presensi_karyawan VALUES ('PKR008', 'KRY003', '2025-09-02', '08:00', '17:00', 'Hadir', 'Shift Pagi');

-- ================================================
-- DATA PRESENSI PELANGGAN (MEMBER)
-- ================================================
INSERT INTO presensi_pelanggan VALUES ('PPL001', 'MBR001', 'KLS001', '2025-09-01', '07:50', '09:15', 'Hadir', 'Ikut kelas Zumba');
INSERT INTO presensi_pelanggan VALUES ('PPL002', 'MBR002', 'KLS003', '2025-09-02', '09:50', '11:10', 'Hadir', 'Ikut kelas Yoga');
INSERT INTO presensi_pelanggan VALUES ('PPL003', 'MBR003', 'KLS002', '2025-09-03', '15:55', '17:15', 'Hadir', 'Ikut kelas Muay Thai');
INSERT INTO presensi_pelanggan VALUES ('PPL004', 'MBR004', NULL, '2025-09-03', '18:00', '19:30', 'Hadir', 'Latihan mandiri');
INSERT INTO presensi_pelanggan VALUES ('PPL005', 'MBR005', NULL, '2025-09-04', '-', '-', 'Tidak Hadir', 'Konfirmasi berhalangan');
INSERT INTO presensi_pelanggan VALUES ('PPL006', 'MBR006', 'KLS004', '2025-09-04', '06:50', '08:10', 'Hadir', 'Ikut kelas HIIT');
INSERT INTO presensi_pelanggan VALUES ('PPL007', 'MBR007', 'KLS008', '2025-09-05', '16:55', '18:15', 'Hadir', 'Ikut kelas CrossFit');
INSERT INTO presensi_pelanggan VALUES ('PPL008', 'MBR008', NULL, '2025-09-05', '17:30', '19:00', 'Hadir', 'Cardio & Treadmill');
INSERT INTO presensi_pelanggan VALUES ('PPL009', 'MBR001', 'KLS005', '2025-09-06', '08:50', '10:15', 'Hadir', 'Ikut kelas Body Combat');
INSERT INTO presensi_pelanggan VALUES ('PPL010', 'MBR002', NULL, '2025-09-06', '-', '-', 'Izin', 'Reschedule sesi');

-- ================================================
-- QUERY UNTUK LAPORAN
-- ================================================

-- Laporan Data Seluruh Member
-- SELECT id_member, nama, jenis_kelamin, tempat_lahir, tanggal_lahir, alamat, no_hp, email, tanggal_daftar FROM member ORDER BY id_member;

-- Laporan Data / Kinerja Trainer
-- SELECT t.id_trainer, t.nama, t.spesialisasi, t.no_hp, t.status, COUNT(j.id_jadwal) AS total_kelas
-- FROM personal_trainer t
-- LEFT JOIN jadwal_kelas j ON t.id_trainer = j.id_trainer
-- GROUP BY t.id_trainer ORDER BY t.id_trainer;

-- Laporan Transaksi Membership
-- SELECT pm.id_pendaftaran, m.nama AS nama_member, p.nama_paket, pm.tanggal_daftar, pm.tanggal_expired, pm.status
-- FROM pendaftaran_membership pm
-- JOIN member m ON pm.id_member = m.id_member
-- JOIN paket_membership p ON pm.id_paket = p.id_paket
-- ORDER BY pm.id_pendaftaran;

-- Laporan Rekap Jadwal Latihan Harian
-- SELECT j.id_jadwal, m.nama AS nama_member, k.nama_kelas, t.nama AS nama_trainer, j.hari, j.jam, j.tanggal
-- FROM jadwal_kelas j
-- JOIN member m ON j.id_member = m.id_member
-- JOIN kelas k ON j.id_kelas = k.id_kelas
-- JOIN personal_trainer t ON j.id_trainer = t.id_trainer
-- ORDER BY j.tanggal, j.jam;

-- Laporan Paket Keanggotaan (Membership)
-- SELECT p.id_paket, p.nama_paket, p.durasi_bulan, p.harga, p.fasilitas, COUNT(pm.id_pendaftaran) AS total_pendaftar
-- FROM paket_membership p
-- LEFT JOIN pendaftaran_membership pm ON p.id_paket = pm.id_paket
-- GROUP BY p.id_paket ORDER BY p.id_paket;

-- Laporan Data Kelas Fitness
-- SELECT k.id_kelas, k.nama_kelas, k.deskripsi, k.kapasitas, COUNT(j.id_jadwal) AS total_jadwal
-- FROM kelas k
-- LEFT JOIN jadwal_kelas j ON k.id_kelas = j.id_kelas
-- GROUP BY k.id_kelas ORDER BY k.id_kelas;

-- Laporan Data Pembayaran
-- SELECT b.id_billing, m.nama AS nama_member, p.nama_paket, t.nama AS nama_trainer, b.tanggal_bayar, b.jumlah_bayar, b.metode_bayar, b.status_bayar
-- FROM billing b
-- JOIN member m ON b.id_member = m.id_member
-- JOIN paket_membership p ON b.id_paket = p.id_paket
-- LEFT JOIN personal_trainer t ON b.id_trainer = t.id_trainer
-- ORDER BY b.tanggal_bayar DESC, b.id_billing;

-- Laporan Data Presensi Karyawan
-- SELECT pk.id_presensi, k.id_karyawan, k.nama AS nama_karyawan, k.jabatan, pk.tanggal, pk.jam_masuk, pk.jam_keluar, pk.status_kehadiran, pk.keterangan
-- FROM presensi_karyawan pk
-- JOIN karyawan k ON pk.id_karyawan = k.id_karyawan
-- ORDER BY pk.tanggal DESC, pk.id_presensi;

-- Laporan Data Presensi Pelanggan
-- SELECT pp.id_presensi, m.id_member, m.nama AS nama_member, k.nama_kelas, pp.tanggal, pp.jam_checkin, pp.jam_checkout, pp.status_kehadiran, pp.keterangan
-- FROM presensi_pelanggan pp
-- JOIN member m ON pp.id_member = m.id_member
-- LEFT JOIN kelas k ON pp.id_kelas = k.id_kelas
-- ORDER BY pp.tanggal DESC, pp.id_presensi;


-- ================================================
-- TABEL PROGRES TUBUH MEMBER
-- ================================================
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

-- ================================================
-- TABEL SESI PRIVAT PERSONAL TRAINER (PT)
-- ================================================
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

-- ================================================
-- TABEL PRODUK (F&B & MERCHANDISE)
-- ================================================
CREATE TABLE IF NOT EXISTS produk (
    id_produk VARCHAR(10) PRIMARY KEY,
    nama_produk VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    harga INT NOT NULL,
    stok INT NOT NULL DEFAULT 0
);

-- ================================================
-- TABEL PENJUALAN PRODUK
-- ================================================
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

-- ================================================
-- TABEL PENGELUARAN OPERASIONAL
-- ================================================
CREATE TABLE IF NOT EXISTS pengeluaran (
    id_pengeluaran VARCHAR(10) PRIMARY KEY,
    tanggal DATE NOT NULL,
    kategori VARCHAR(60) NOT NULL,
    deskripsi VARCHAR(255) NOT NULL,
    jumlah INT NOT NULL
);

-- ================================================
-- TABEL ALAT GYM & MAINTENANCE
-- ================================================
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

-- ================================================
-- DATA SAMPLE FITUR TAMBAHAN
-- ================================================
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
