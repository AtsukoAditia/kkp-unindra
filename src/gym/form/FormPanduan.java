package gym.form;

import gym.komponen.PanelGradient;
import gym.komponen.SwingUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

/**
 * Halaman Panduan Penggunaan Aplikasi untuk staf non-IT lengkap dengan tombol buka/simpan PDF.
 */
public class FormPanduan extends JInternalFrame {

    private static final String PDF_RESOURCE = "/gym/assets/Panduan_Pengguna_Ikigai_Fitness.pdf";

    private final Map<String, String> chapters = new LinkedHashMap<>();
    private final JEditorPane editorPane = new JEditorPane();

    public FormPanduan() {
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Panduan Penggunaan Aplikasi");
        setSize(1020, 620);
        setLayout(new BorderLayout());

        initChapters();

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(22, 160, 133));
        header.setPreferredSize(new Dimension(0, 48));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        JLabel lblTitle = new JLabel("Buku Panduan Pengguna — Ikigai Fitness");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle, BorderLayout.WEST);

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        btnBar.setOpaque(false);

        JButton btnBukaPdf = new JButton("Buka Panduan PDF");
        btnBukaPdf.setBackground(new Color(230, 126, 34));
        btnBukaPdf.setForeground(Color.WHITE);
        btnBukaPdf.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBukaPdf.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBukaPdf.addActionListener(e -> bukaPdf());

        JButton btnSimpanPdf = new JButton("Simpan Salinan PDF");
        btnSimpanPdf.setBackground(new Color(44, 62, 80));
        btnSimpanPdf.setForeground(Color.WHITE);
        btnSimpanPdf.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimpanPdf.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSimpanPdf.addActionListener(e -> simpanPdf());

        SwingUtil.makeOpaque(btnBukaPdf, btnSimpanPdf);
        btnBar.add(btnBukaPdf);
        btnBar.add(btnSimpanPdf);
        header.add(btnBar, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Left Chapter Navigation
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String key : chapters.keySet()) {
            listModel.addElement(key);
        }
        JList<String> listBab = new JList<>(listModel);
        listBab.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listBab.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        listBab.setBackground(new Color(248, 249, 250));
        listBab.setFixedCellHeight(36);
        listBab.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean s, boolean f) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(l, v, i, s, f);
                lbl.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 10));
                if (s) {
                    lbl.setBackground(new Color(22, 160, 133));
                    lbl.setForeground(Color.WHITE);
                    lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                } else {
                    lbl.setBackground(new Color(248, 249, 250));
                    lbl.setForeground(new Color(44, 62, 80));
                }
                return lbl;
            }
        });

        JScrollPane leftScroll = new JScrollPane(listBab);
        leftScroll.setPreferredSize(new Dimension(270, 0));
        leftScroll.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(220, 224, 228)));
        add(leftScroll, BorderLayout.WEST);

        // Right HTML Reader
        editorPane.setContentType("text/html");
        editorPane.setEditable(false);
        editorPane.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
        editorPane.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        editorPane.setBackground(Color.WHITE);
        editorPane.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JScrollPane rightScroll = new JScrollPane(editorPane);
        rightScroll.setBorder(null);
        rightScroll.getVerticalScrollBar().setUnitIncrement(16);
        add(rightScroll, BorderLayout.CENTER);

        listBab.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String sel = listBab.getSelectedValue();
                if (sel != null) {
                    editorPane.setText(wrapHtml(chapters.get(sel)));
                    editorPane.setCaretPosition(0);
                }
            }
        });
        listBab.setSelectedIndex(0);
    }

    public static void bukaPdf() {
        try {
            File tmp = File.createTempFile("Panduan_Pengguna_Ikigai_Fitness_", ".pdf");
            tmp.deleteOnExit();
            if (!copyPdfResource(tmp)) {
                JOptionPane.showMessageDialog(null, "File PDF panduan tidak ditemukan di dalam aplikasi.");
                return;
            }
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(tmp);
            } else {
                JOptionPane.showMessageDialog(null, "PDF tersimpan sementara di:\n" + tmp.getAbsolutePath());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Gagal membuka PDF: " + ex.getMessage());
        }
    }

    private void simpanPdf() {
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("Panduan_Pengguna_Ikigai_Fitness.pdf"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File target = fc.getSelectedFile();
        if (!target.getName().toLowerCase().endsWith(".pdf")) {
            target = new File(target.getAbsolutePath() + ".pdf");
        }
        try {
            if (copyPdfResource(target)) {
                JOptionPane.showMessageDialog(this, "Panduan PDF berhasil disimpan ke:\n" + target.getAbsolutePath());
            } else {
                JOptionPane.showMessageDialog(this, "File sumber PDF tidak ditemukan.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan PDF: " + ex.getMessage());
        }
    }

    private static boolean copyPdfResource(File dest) throws Exception {
        try (InputStream in = FormPanduan.class.getResourceAsStream(PDF_RESOURCE)) {
            if (in == null) return false;
            try (FileOutputStream out = new FileOutputStream(dest)) {
                byte[] buf = new byte[8192];
                int len;
                while ((len = in.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
            return true;
        }
    }

    private String wrapHtml(String body) {
        return "<html><body style='font-family:Segoe UI,Arial; font-size:13px; color:#2c3e50;'>"
                + body + "</body></html>";
    }

    private void initChapters() {
        chapters.put("0. Persiapan & Cara Mulai",
            "<h2 style='color:#16a085;'>Persiapan &amp; Cara Membuka Aplikasi</h2>"
            + "<p>Panduan ini disusun langkah demi langkah untuk staf operasional (Admin, Kasir, dan Resepsionis) tanpa istilah IT yang rumit.</p>"
            + "<ol>"
            + "<li>Pastikan komputer sudah tersambung ke <b>internet</b> agar data antar komputer tersinkron otomatis ke server pusat.</li>"
            + "<li>Buka folder aplikasi <b>Ikigai Fitness</b>.</li>"
            + "<li>Klik dua kali file <b><code>jalankan.bat</code></b>.</li>"
            + "<li>Tunggu beberapa detik sampai jendela <b>Login - Ikigai Fitness</b> muncul.</li>"
            + "</ol>"
            + "<div style='background-color:#eafaf1; border:1px solid #27ae60; padding:10px;'>"
            + "<b>Tips Penting:</b> Jangan tutup layar hitam kecil (Command Prompt) selama aplikasi dipakai, cukup biarkan di taskbar. Jika layar hitam ditutup, aplikasi akan ikut tertutup.</div>"
            + "<p>Untuk versi cetak/offline yang lengkap, klik tombol <b>Buka Panduan PDF</b> di kanan atas halaman ini.</p>");

        chapters.put("1. Login & Hak Akses (Role)",
            "<h2 style='color:#16a085;'>Cara Login &amp; Pembagian Tugas (Role)</h2>"
            + "<ol>"
            + "<li>Ketikkan <b>Username</b> dan <b>Password</b> pada kotak login (perhatikan huruf besar/kecil).</li>"
            + "<li>Klik tombol <b>MASUK</b> atau tekan tombol <b>Enter</b>.</li>"
            + "</ol>"
            + "<table border='1' cellpadding='6' cellspacing='0' width='100%' style='border-color:#dcdde1;'>"
            + "<tr style='background-color:#2c3e50; color:#ffffff;'><th>Role</th><th>Akun Contoh</th><th>Menu yang Bisa Diakses</th></tr>"
            + "<tr><td><b>Admin</b></td><td><code>admin</code> / <code>admin123</code></td><td>Seluruh menu tanpa batas, termasuk Manajemen User &amp; Backup Database.</td></tr>"
            + "<tr><td><b>Kasir</b></td><td><code>kasir</code> / <code>kasir123</code></td><td>Dashboard, Billing/Pembayaran, POS Penjualan Produk, Pengeluaran, Laporan Pembayaran &amp; Keuangan.</td></tr>"
            + "<tr><td><b>Resepsionis</b></td><td><code>resepsionis</code> / <code>resep123</code></td><td>Dashboard, Member, Trainer, Kelas, Alat Gym, Pendaftaran, Jadwal, Sesi PT, Progres Member, Presensi, dan Laporan terkait.</td></tr>"
            + "</table>");

        chapters.put("2. Mengenal Dashboard & Navigasi",
            "<h2 style='color:#16a085;'>Tampilan Utama &amp; Dashboard Home</h2>"
            + "<ul>"
            + "<li><b>Header Atas:</b> Menampilkan nama aplikasi, <b>tanggal &amp; jam sistem berjalan otomatis</b>, dan nama user yang sedang login.</li>"
            + "<li><b>Sidebar Kiri:</b> Klik judul kategori (<i>MASTER DATA</i>, <i>TRANSAKSI &amp; OPERASIONAL</i>, <i>LAPORAN / REPORT</i>) untuk membuka atau menutup daftar menunya.</li>"
            + "<li><b>Dashboard Home:</b> Menampilkan 6 kartu ringkasan (Total Pelanggan, Pelatih &amp; Karyawan, Membership Aktif / H-7, Laba Bersih, Alat Gym, Stok Tipis &amp; Presensi) serta 3 tabel pantauan:</li>"
            + "</ol>"
            + "<ol>"
            + "<li><b>Pengingat Membership (H-7 / Expired):</b> Member yang masa aktifnya sisa 7 hari atau sudah lewat agar segera dihubungi.</li>"
            + "<li><b>Alert Alat Rusak &amp; Stok Tipis:</b> Alat yang butuh servis dan barang yang stoknya tersisa 5 atau kurang.</li>"
            + "<li><b>Pembayaran Terbaru:</b> Daftar transaksi billing terakhir.</li>"
            + "</ol>"
            + "<p>Klik tombol <b>Refresh Data</b> kapan saja untuk memuat angka terbaru.</p>");

        chapters.put("3. Dasar Tambah, Edit, Hapus & Tabel",
            "<h2 style='color:#16a085;'>Cara Dasar Mengelola Data di Semua Form</h2>"
            + "<ul>"
            + "<li><b>Simpan (Hijau):</b> Menyimpan data baru. Pastikan kolom ID (misal <code>MBR201</code>) belum dipakai sebelumnya.</li>"
            + "<li><b>Edit (Biru):</b> Klik dulu baris datanya pada tabel di bawah agar kolom terisi otomatis, ubah kolom yang perlu, lalu klik <b>Edit</b>.</li>"
            + "<li><b>Hapus (Merah):</b> Klik baris pada tabel, klik <b>Hapus</b>, lalu pilih <b>Yes</b>.</li>"
            + "<li><b>Reset (Oranye):</b> Membersihkan semua kotak ketikan agar siap mengetik data baru.</li>"
            + "<li><b>Pagination Tabel:</b> Di bawah setiap tabel terdapat tombol <code>&lt;&lt;</code>, <code>&lt; Prev</code>, <code>Next &gt;</code>, <code>&gt;&gt;</code> dan pilihan <b>Tampilkan</b> (10 / 20 / 50 / 100 / Semua) untuk mengatur jumlah baris per halaman.</li>"
            + "<li><b>Format Tanggal:</b> Selalu ketik <b>Tahun-Bulan-Tanggal</b>, contoh: <code>2026-12-17</code>.</li>"
            + "</ul>");

        chapters.put("4. Master: Member, Trainer, Karyawan",
            "<h2 style='color:#16a085;'>Master Data SDM &amp; Pelanggan</h2>"
            + "<h3>4.1. Data Member</h3>"
            + "<p>Isi ID Member, Nama, Jenis Kelamin, Tempat &amp; Tanggal Lahir (<code>yyyy-MM-dd</code>), Alamat, No HP, Email, dan Tanggal Daftar, lalu klik <b>Simpan</b>.</p>"
            + "<h3>4.2. Data Personal Trainer</h3>"
            + "<p>Isi ID Trainer, Nama, Spesialisasi (misal <i>Yoga &amp; Pilates</i>), No HP, Email, dan Status (<code>Aktif</code> / <code>Tidak Aktif</code>), lalu klik <b>Simpan</b>.</p>"
            + "<h3>4.3. Data Karyawan (Khusus Admin)</h3>"
            + "<p>Catat staf seperti Resepsionis, Kasir, Kebersihan, dan Teknisi. Nama karyawan di sini akan muncul otomatis di form <i>Presensi Karyawan</i>.</p>");

        chapters.put("5. Master: Paket, Kelas & Alat Gym",
            "<h2 style='color:#16a085;'>Master Data Paket, Kelas &amp; Alat Gym</h2>"
            + "<h3>5.1. Paket Membership (Khusus Admin)</h3>"
            + "<p>Isi ID Paket, Nama Paket, Durasi dalam bulan (angka saja, misal <code>3</code>), Harga dalam angka tanpa titik (misal <code>650000</code>), dan Fasilitas.</p>"
            + "<h3>5.2. Data Kelas</h3>"
            + "<p>Isi ID Kelas, Nama Kelas (Zumba, Yoga, Muay Thai, dll.), Deskripsi, dan <b>Kapasitas</b> maksimal peserta. Sistem akan otomatis menjaga agar pendaftar tidak melebihi kapasitas.</p>"
            + "<h3>5.3. Inventaris Alat Gym (2 Tab)</h3>"
            + "<ul>"
            + "<li><b>Tab Data Alat Gym:</b> Catat nama alat, kategori, kondisi (<code>Baik</code> / <code>Perlu Servis</code> / <code>Rusak</code>), tanggal beli, dan catatan.</li>"
            + "<li><b>Tab Log Maintenance Alat:</b> Catat riwayat perbaikan alat, tindakan servis, biaya, nama teknisi, dan status pengerjaan.</li>"
            + "</ul>");

        chapters.put("6. Transaksi: Membership, Kelas & Sesi PT",
            "<h2 style='color:#16a085;'>Transaksi Membership, Jadwal &amp; Sesi Privat PT</h2>"
            + "<h3>6.1. Pendaftaran Membership</h3>"
            + "<ul>"
            + "<li>Isi ID Pendaftaran, ID Member, ID Paket, Tgl Daftar, Tgl Expired, dan Status (<code>Aktif</code> / <code>Expired</code> / <code>Freeze</code>).</li>"
            + "<li><b>Perpanjang:</b> Klik baris member di tabel, lalu klik tombol <b>Perpanjang</b>—masa berlaku otomatis bertambah sesuai durasi paketnya.</li>"
            + "<li><b>Freeze / Aktif:</b> Klik baris member di tabel, lalu klik <b>Freeze / Aktif</b> untuk menjeda sementara atau mengaktifkan lagi keanggotaan.</li>"
            + "</ul>"
            + "<h3>6.2. Jadwal Kelas &amp; Trainer</h3>"
            + "<p>Masukkan jadwal latihan member. Saat klik <b>Simpan</b>, sistem otomatis mengecek kuota kapasitas kelas pada tanggal tersebut—jika sudah penuh akan muncul peringatan <i>Kuota Penuh</i>.</p>"
            + "<h3>6.3. Sesi Privat PT</h3>"
            + "<p>Catat paket latihan 1-on-1 dengan Personal Trainer. Setiap member selesai latihan 1 pertemuan, klik barisnya di tabel lalu klik tombol <b>Pakai 1 Sesi</b> agar sisa sesi berkurang otomatis.</p>");

        chapters.put("7. Transaksi: Progres & Presensi",
            "<h2 style='color:#16a085;'>Progres Tubuh Member &amp; Presensi Harian</h2>"
            + "<h3>7.1. Progres Tubuh Member</h3>"
            + "<p>Pilih Member, masukkan Berat (kg) dan Tinggi (cm), lalu klik <b>Hitung BMI</b> agar nilai BMI terhitung otomatis sebelum klik <b>Simpan</b>.</p>"
            + "<h3>7.2. Presensi Pelanggan (Check-in Cepat)</h3>"
            + "<p>Pilih nama Pelanggan (Member), lalu klik tombol <b>Cek</b> di sebelah namanya untuk memeriksa apakah membership masih <b>AKTIF</b> atau sudah <b>EXPIRED / FREEZE</b>. Setelah itu pilih Kelas (atau biarkan <i>Latihan Mandiri</i>), isi jam check-in/out, dan klik <b>Simpan</b>.</p>"
            + "<h3>7.3. Presensi Karyawan</h3>"
            + "<p>Pilih Karyawan, tanggal, jam masuk, jam keluar, dan status kehadiran (<code>Hadir</code>, <code>Izin</code>, <code>Sakit</code>, atau <code>Alpha</code>), lalu klik <b>Simpan</b>.</p>");

        chapters.put("8. Kasir: Billing, Struk, POS & Pengeluaran",
            "<h2 style='color:#16a085;'>Menu Kasir: Billing, POS Produk &amp; Pengeluaran</h2>"
            + "<h3>8.1. Billing / Pembayaran &amp; Cetak Struk</h3>"
            + "<p>Catat pembayaran paket membership (Cash / Transfer / E-Wallet) dan statusnya (Lunas / Belum Lunas). Untuk mencetak bukti bayar, klik baris di tabel lalu klik tombol <b>Cetak Struk</b>.</p>"
            + "<h3>8.2. POS Penjualan Produk &amp; Stok</h3>"
            + "<ul>"
            + "<li><b>Tab Transaksi Penjualan:</b> Pilih Member (atau <i>Umum</i>), pilih Produk, ketik Qty, klik <b>Hitung</b>, lalu klik <b>Bayar &amp; Simpan</b>. Stok produk otomatis berkurang.</li>"
            + "<li><b>Tab Master Produk &amp; Stok:</b> Untuk menambah produk baru atau menambah stok barang masuk.</li>"
            + "</ul>"
            + "<h3>8.3. Pengeluaran Operasional</h3>"
            + "<p>Catat biaya listrik, air, gaji, atau perbaikan alat agar laporan Laba Rugi akurat.</p>");

        chapters.put("9. 12 Laporan, Filter, Export & Sistem",
            "<h2 style='color:#16a085;'>Laporan, Filter Tanggal, Export Excel &amp; Sistem</h2>"
            + "<p>Tersedia <b>12 jenis laporan</b> (Pelanggan, Pelatih, Paket Keanggotaan, Transaksi Membership, Kelas Fitness, Jadwal Kelas, Presensi Karyawan, Presensi Pelanggan, Inventaris Alat, Komisi Trainer, Data Pembayaran, dan Laporan Keuangan Laba Rugi).</p>"
            + "<ul>"
            + "<li><b>Filter Periode:</b> Pilih <i>Semua</i>, <i>Hari Ini</i>, <i>7 Hari Terakhir</i>, <i>1 Bulan Terakhir</i>, <i>Tahun Ini</i>, atau ketik tanggal <i>Custom</i> lalu klik <b>Terapkan</b>.</li>"
            + "<li><b>Export Excel:</b> Klik <b>Export Excel</b> untuk menyimpan seluruh data tabel menjadi file <code>.csv</code> yang bisa dibuka langsung di Microsoft Excel.</li>"
            + "<li><b>Cetak Laporan:</b> Klik <b>Cetak Laporan</b> untuk mencetak langsung ke printer.</li>"
            + "<li><b>Menu Sistem Atas:</b> Gunakan <i>Backup Database (.sql)</i> untuk menyimpan cadangan data, <i>Cek Koneksi Database</i> untuk cek jaringan, dan <i>Logout / Exit</i> untuk keluar.</li>"
            + "</ul>");

        chapters.put("10. Alur Kerja Harian & Solusi Masalah",
            "<h2 style='color:#16a085;'>Alur Kerja Harian &amp; Solusi Masalah Umum</h2>"
            + "<h3>Alur Penerimaan Member Baru</h3>"
            + "<ol>"
            + "<li><b>Resepsionis:</b> Input biodata di <i>Data Member</i> → daftarkan paket di <i>Pendaftaran Membership</i>.</li>"
            + "<li><b>Kasir:</b> Input pembayaran di <i>Billing / Pembayaran</i> → klik <b>Cetak Struk</b>.</li>"
            + "<li><b>Saat Member Datang Latihan:</b> Buka <i>Presensi Pelanggan</i> → klik <b>Cek</b> status membership → catat jam check-in.</li>"
            + "</ol>"
            + "<h3>Solusi Jika Ada Kendala</h3>"
            + "<ul>"
            + "<li><b>Gagal koneksi:</b> Cek Wi-Fi/internet lalu klik <i>Sistem → Cek Koneksi Database</i>.</li>"
            + "<li><b>Duplicate entry:</b> Kode ID sudah dipakai; ganti dengan kode ID baru, atau klik <b>Edit</b> jika ingin mengubah data lama.</li>"
            + "<li><b>Data hanya tampil 20 baris:</b> Gunakan tombol <b>Next &gt;</b> atau ubah <b>Tampilkan</b> menjadi <code>50</code>, <code>100</code>, atau <code>Semua</code> di bawah tabel.</li>"
            + "</ul>");
    }
}
