package gym.form;

import gym.komponen.PanelDashboard;
import gym.komponen.PanelSidebar;
import gym.koneksi.ApiClient;
import gym.koneksi.KoneksiDatabase;
import gym.koneksi.SessionUser;
import gym.report.LaporanAlatGym;
import gym.report.LaporanKelas;
import gym.report.LaporanKeuangan;
import gym.report.LaporanKomisiTrainer;
import gym.report.LaporanMember;
import gym.report.LaporanPaketMembership;
import gym.report.LaporanPembayaran;
import gym.report.LaporanPresensiKaryawan;
import gym.report.LaporanPresensiPelanggan;
import gym.report.LaporanRekapJadwal;
import gym.report.LaporanTrainer;
import gym.report.LaporanTransaksiMembership;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

public class FormMenuUtama extends javax.swing.JFrame {

    private String namaAdmin;
    private PanelDashboard panelDashboard;
    private PanelSidebar panelSidebar;

    public FormMenuUtama() {
        this("Admin");
    }

    public FormMenuUtama(String namaAdmin) {
        this.namaAdmin = namaAdmin;
        initComponents();
        java.awt.Image appIcon = gym.komponen.SwingUtil.loadAppIcon();
        if (appIcon != null) setIconImage(appIcon);
        lblUser.setText("Login: " + namaAdmin + "  ");
        startLiveClock();
        initSidebar();
        initDashboard();
        setExtendedState(MAXIMIZED_BOTH);
    }

    private void startLiveClock() {
        final java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern(
                "EEEE, dd MMM yyyy  |  HH:mm:ss", new java.util.Locale("id", "ID"));
        final Runnable updateClock = () -> {
            String now = java.time.LocalDateTime.now().format(fmt);
            lblUser.setText(now + "   |   Login: " + namaAdmin + "  ");
        };
        updateClock.run();
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> updateClock.run());
        timer.start();
    }

    private void initSidebar() {
        panelSidebar = new PanelSidebar(this::handleNavigation);
        getContentPane().add(panelSidebar, java.awt.BorderLayout.WEST);
    }

    private void handleNavigation(String key) {
        switch (key) {
            case "dashboard":
                for (JInternalFrame f : desktopPane.getAllFrames()) {
                    f.dispose();
                }
                if (panelDashboard != null) panelDashboard.refreshData();
                lblStatus.setText("   Dashboard Home");
                break;
            case "member": openForm(new FormMember()); break;
            case "trainer": openForm(new FormPersonalTrainer()); break;
            case "karyawan": openForm(new FormKaryawan()); break;
            case "paket": openForm(new FormPaketMembership()); break;
            case "kelas": openForm(new FormKelas()); break;
            case "pendaftaran": openForm(new FormPendaftaranMembership()); break;
            case "jadwal": openForm(new FormJadwalKelas()); break;
            case "billing": openForm(new FormBilling()); break;
            case "presensi_karyawan": openForm(new FormPresensiKaryawan()); break;
            case "presensi_pelanggan": openForm(new FormPresensiPelanggan()); break;
            case "alat": openForm(new FormAlatGym()); break;
            case "progres": openForm(new FormProgresMember()); break;
            case "sesi_pt": openForm(new FormSesiPT()); break;
            case "penjualan": openForm(new FormPenjualanProduk()); break;
            case "pengeluaran": openForm(new FormPengeluaran()); break;
            case "user": openForm(new FormManajemenUser()); break;
            case "panduan": openForm(new FormPanduan()); break;
            case "lap_member": new LaporanMember().setVisible(true); break;
            case "lap_trainer": new LaporanTrainer().setVisible(true); break;
            case "lap_paket": new LaporanPaketMembership().setVisible(true); break;
            case "lap_transaksi": new LaporanTransaksiMembership().setVisible(true); break;
            case "lap_kelas": new LaporanKelas().setVisible(true); break;
            case "lap_jadwal": new LaporanRekapJadwal().setVisible(true); break;
            case "lap_pembayaran": new LaporanPembayaran().setVisible(true); break;
            case "lap_presensi_karyawan": new LaporanPresensiKaryawan().setVisible(true); break;
            case "lap_presensi_pelanggan": new LaporanPresensiPelanggan().setVisible(true); break;
            case "lap_alat": new LaporanAlatGym().setVisible(true); break;
            case "lap_keuangan": new LaporanKeuangan().setVisible(true); break;
            case "lap_komisi": new LaporanKomisiTrainer().setVisible(true); break;
        }
    }

    private void initDashboard() {
        panelDashboard = new PanelDashboard(namaAdmin);
        desktopPane.add(panelDashboard, javax.swing.JLayeredPane.DEFAULT_LAYER);
        desktopPane.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                int w = desktopPane.getWidth();
                int h = desktopPane.getHeight();
                panelDashboard.setBounds(0, 0, w, h);
                panelDashboard.revalidate();
                for (JInternalFrame f : desktopPane.getAllFrames()) {
                    f.setBounds(0, 0, w, h);
                    f.revalidate();
                }
            }
        });
        panelDashboard.setBounds(0, 0, 1024, 600);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new gym.komponen.PanelGradient();
        lblHeader = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        statusPanel = new javax.swing.JPanel();
        lblStatus = new javax.swing.JLabel();
        lblVersion = new javax.swing.JLabel();
        desktopPane = new gym.komponen.DesktopPaneGym();
        menuBar = new javax.swing.JMenuBar();
        menuSistem = new javax.swing.JMenu();
        miRefreshDashboard = new javax.swing.JMenuItem();
        miCekKoneksi = new javax.swing.JMenuItem();
        miTentang = new javax.swing.JMenuItem();
        menuJendela = new javax.swing.JMenu();
        miToggleSidebar = new javax.swing.JMenuItem();
        miTutupSemua = new javax.swing.JMenuItem();
        menuKeluar = new javax.swing.JMenu();
        miLogout = new javax.swing.JMenuItem();
        miExit = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ikigai Fitness - Fitness Center Management");
        getContentPane().setLayout(new java.awt.BorderLayout());

        headerPanel.setPreferredSize(new java.awt.Dimension(0, 50));
        headerPanel.setLayout(new java.awt.BorderLayout());

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("    Ikigai Fitness - FITNESS CENTER MANAGEMENT");
        headerPanel.add(lblHeader, java.awt.BorderLayout.WEST);

        lblUser.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblUser.setForeground(new java.awt.Color(189, 195, 199));
        lblUser.setText("Login: Admin  ");
        headerPanel.add(lblUser, java.awt.BorderLayout.EAST);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        statusPanel.setBackground(new java.awt.Color(52, 73, 94));
        statusPanel.setPreferredSize(new java.awt.Dimension(0, 28));
        statusPanel.setLayout(new java.awt.BorderLayout());

        lblStatus.setFont(new java.awt.Font("Segoe UI", 0, 11));
        lblStatus.setForeground(new java.awt.Color(149, 165, 166));
        lblStatus.setText("   Siap");
        statusPanel.add(lblStatus, java.awt.BorderLayout.WEST);

        lblVersion.setFont(new java.awt.Font("Segoe UI", 0, 11));
        lblVersion.setForeground(new java.awt.Color(149, 165, 166));
        lblVersion.setText("Ikigai Fitness v1.0.0   ");
        statusPanel.add(lblVersion, java.awt.BorderLayout.EAST);

        getContentPane().add(statusPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(desktopPane, java.awt.BorderLayout.CENTER);

        menuSistem.setFont(new java.awt.Font("Segoe UI", 1, 13));
        menuSistem.setText("  Sistem  ");

        miRefreshDashboard.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miRefreshDashboard.setText("  Refresh Dashboard");
        miRefreshDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miRefreshDashboardActionPerformed(evt);
            }
        });
        menuSistem.add(miRefreshDashboard);

        miCekKoneksi.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miCekKoneksi.setText("  Cek Koneksi Database");
        miCekKoneksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miCekKoneksiActionPerformed(evt);
            }
        });
        menuSistem.add(miCekKoneksi);

        javax.swing.JMenuItem miBackupDb = new javax.swing.JMenuItem();
        miBackupDb.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miBackupDb.setText("  Backup Database (.sql)");
        miBackupDb.addActionListener(e -> backupDatabase());
        menuSistem.add(miBackupDb);

        miTentang.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miTentang.setText("  Tentang Aplikasi");
        miTentang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miTentangActionPerformed(evt);
            }
        });
        menuSistem.add(miTentang);

        menuBar.add(menuSistem);

        menuJendela.setFont(new java.awt.Font("Segoe UI", 1, 13));
        menuJendela.setText("  Jendela  ");

        miToggleSidebar.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miToggleSidebar.setText("  Tampilkan / Sembunyikan Sidebar");
        miToggleSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miToggleSidebarActionPerformed(evt);
            }
        });
        menuJendela.add(miToggleSidebar);

        miTutupSemua.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miTutupSemua.setText("  Tutup Semua Form");
        miTutupSemua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miTutupSemuaActionPerformed(evt);
            }
        });
        menuJendela.add(miTutupSemua);

        menuBar.add(menuJendela);

        javax.swing.JMenu menuBantuan = new javax.swing.JMenu();
        menuBantuan.setFont(new java.awt.Font("Segoe UI", 1, 13));
        menuBantuan.setText("  Bantuan  ");

        javax.swing.JMenuItem miPanduan = new javax.swing.JMenuItem();
        miPanduan.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miPanduan.setText("  Buku Panduan (Tutorial)");
        miPanduan.addActionListener(e -> openForm(new FormPanduan()));
        menuBantuan.add(miPanduan);

        javax.swing.JMenuItem miPanduanPdf = new javax.swing.JMenuItem();
        miPanduanPdf.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miPanduanPdf.setText("  Buka Panduan PDF");
        miPanduanPdf.addActionListener(e -> FormPanduan.bukaPdf());
        menuBantuan.add(miPanduanPdf);

        menuBar.add(menuBantuan);

        menuKeluar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        menuKeluar.setText("  Keluar  ");

        miLogout.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miLogout.setText("  Logout");
        miLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLogoutActionPerformed(evt);
            }
        });
        menuKeluar.add(miLogout);

        miExit.setFont(new java.awt.Font("Segoe UI", 0, 13));
        miExit.setText("  Exit");
        miExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miExitActionPerformed(evt);
            }
        });
        menuKeluar.add(miExit);

        menuBar.add(menuKeluar);

        setJMenuBar(menuBar);

        setSize(new java.awt.Dimension(1024, 700));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void miRefreshDashboardActionPerformed(java.awt.event.ActionEvent evt) {
        if (panelDashboard != null) {
            panelDashboard.refreshData();
            lblStatus.setText("   Dashboard diperbarui");
        }
    }

    private void miCekKoneksiActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (ApiClient.USE_LOCAL_DB) {
                java.sql.Connection c = KoneksiDatabase.getKoneksi();
                if (c != null) {
                    c.close();
                    JOptionPane.showMessageDialog(this, "Koneksi database lokal (MySQL/MariaDB) BERHASIL!", "Cek Koneksi", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                ApiClient.ApiResponse res = ApiClient.get("/ping");
                JOptionPane.showMessageDialog(this, "Koneksi API Server: HTTP " + res.status + "\n" + res.body, "Cek Koneksi", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Cek koneksi gagal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void miTentangActionPerformed(java.awt.event.ActionEvent evt) {
        String mode = ApiClient.USE_LOCAL_DB ? "Database Lokal (JDBC MySQL)" : "API Server (" + ApiClient.BASE_URL + ")";
        JOptionPane.showMessageDialog(this,
            "Ikigai Fitness - Fitness Center Management v1.0.0\n"
            + "User Aktif : " + namaAdmin + " (" + SessionUser.getRole() + ")\n"
            + "Mode Koneksi : " + mode,
            "Tentang Aplikasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void backupDatabase() {
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File("backup_db_gym_" + java.time.LocalDate.now() + ".sql"));
        if (fc.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File file = fc.getSelectedFile();
        try (java.sql.Connection conn = KoneksiDatabase.getKoneksi();
             java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(file), "UTF-8"))) {
            if (conn == null) return;
            pw.println("-- Backup Database Ikigai Fitness (" + java.time.LocalDateTime.now() + ")");
            pw.println("USE db_gym;\n");
            java.sql.ResultSet tables = conn.getMetaData().getTables(conn.getCatalog(), null, "%", new String[]{"TABLE"});
            while (tables.next()) {
                String tbl = tables.getString("TABLE_NAME");
                pw.println("-- Data tabel: " + tbl);
                try (java.sql.Statement st = conn.createStatement();
                     java.sql.ResultSet rs = st.executeQuery("SELECT * FROM " + tbl)) {
                    int cols = rs.getMetaData().getColumnCount();
                    while (rs.next()) {
                        StringBuilder sb = new StringBuilder("INSERT IGNORE INTO " + tbl + " VALUES (");
                        for (int i = 1; i <= cols; i++) {
                            if (i > 1) sb.append(", ");
                            String v = rs.getString(i);
                            if (v == null) sb.append("NULL");
                            else sb.append("'").append(v.replace("'", "''")).append("'");
                        }
                        sb.append(");");
                        pw.println(sb.toString());
                    }
                }
                pw.println();
            }
            JOptionPane.showMessageDialog(this, "Backup database berhasil disimpan ke:\n" + file.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal backup: " + ex.getMessage());
        }
    }

    private void miToggleSidebarActionPerformed(java.awt.event.ActionEvent evt) {
        if (panelSidebar != null) {
            panelSidebar.setVisible(!panelSidebar.isVisible());
            revalidate();
        }
    }

    private void miTutupSemuaActionPerformed(java.awt.event.ActionEvent evt) {
        for (JInternalFrame f : desktopPane.getAllFrames()) {
            f.dispose();
        }
        lblStatus.setText("   Semua form ditutup");
    }

    private void miLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miLogoutActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new FormLogin().setVisible(true);
        }
    }//GEN-LAST:event_miLogoutActionPerformed

    private void miExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miExitActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_miExitActionPerformed

    private void openForm(JInternalFrame form) {
        for (JInternalFrame existing : desktopPane.getAllFrames()) {
            existing.dispose();
        }
        gym.komponen.SwingUtil.makeResponsiveFullPage(form);
        desktopPane.add(form);
        int areaWidth = desktopPane.getWidth();
        int areaHeight = desktopPane.getHeight();
        if (areaWidth <= 0 || areaHeight <= 0) {
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            Rectangle screen = ge.getMaximumWindowBounds();
            areaWidth = screen.width - 250;
            areaHeight = screen.height - 120;
        }
        form.setBounds(0, 0, areaWidth, areaHeight);
        form.setVisible(true);
        try {
            form.setMaximum(true);
            form.setSelected(true);
        } catch (Exception ex) {}
        lblStatus.setText("   Halaman aktif: " + form.getTitle());
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormMenuUtama().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private gym.komponen.DesktopPaneGym desktopPane;
    private gym.komponen.PanelGradient headerPanel;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblVersion;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuJendela;
    private javax.swing.JMenu menuKeluar;
    private javax.swing.JMenu menuSistem;
    private javax.swing.JMenuItem miCekKoneksi;
    private javax.swing.JMenuItem miExit;
    private javax.swing.JMenuItem miLogout;
    private javax.swing.JMenuItem miRefreshDashboard;
    private javax.swing.JMenuItem miTentang;
    private javax.swing.JMenuItem miToggleSidebar;
    private javax.swing.JMenuItem miTutupSemua;
    private javax.swing.JPanel statusPanel;
    // End of variables declaration//GEN-END:variables
}
