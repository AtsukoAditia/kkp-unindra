package gym.report;

import gym.koneksi.ApiClient;
import gym.komponen.SwingUtil;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LaporanPresensiPelanggan extends javax.swing.JFrame {

    private DefaultTableModel model;
    private gym.komponen.PanelFilterTanggal filterPanel;

    public LaporanPresensiPelanggan() {
        initComponents();
        panelHeader.setColorStart(new Color(142, 68, 173));
        setLocationRelativeTo(null);
        setupTabel();
        filterPanel = new gym.komponen.PanelFilterTanggal(
                this::muatData,
                () -> SwingUtil.exportTableToCsv(this, tabel, "laporan_presensi_pelanggan"));
        javax.swing.JPanel top = new javax.swing.JPanel(new java.awt.BorderLayout());
        top.add(panelHeader, java.awt.BorderLayout.NORTH);
        top.add(filterPanel, java.awt.BorderLayout.SOUTH);
        getContentPane().add(top, java.awt.BorderLayout.NORTH);
        muatData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new gym.komponen.PanelGradient();
        lblTitle = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        panelFooter = new javax.swing.JPanel();
        lblRingkasan = new javax.swing.JLabel();
        btnCetak = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Data Presensi Pelanggan");
        getContentPane().setLayout(new java.awt.BorderLayout());

        panelHeader.setPreferredSize(new java.awt.Dimension(0, 50));
        panelHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 12));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("LAPORAN DATA PRESENSI PELANGGAN - Ikigai Fitness");
        panelHeader.add(lblTitle);

        getContentPane().add(panelHeader, java.awt.BorderLayout.NORTH);

        tabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"No", "ID Presensi", "ID Member", "Nama Member", "Kelas", "Tanggal", "Check-in", "Check-out", "Status", "Keterangan"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        panelFooter.setBackground(new java.awt.Color(248, 249, 250));
        panelFooter.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 8));

        lblRingkasan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblRingkasan.setForeground(new java.awt.Color(44, 62, 80));
        lblRingkasan.setText("Total Presensi: 0");
        panelFooter.add(lblRingkasan);

        btnCetak.setBackground(new java.awt.Color(142, 68, 173));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak Laporan");
        btnCetak.setBorderPainted(false);
        btnCetak.setFocusPainted(false);
        btnCetak.setPreferredSize(new java.awt.Dimension(150, 35));
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnCetakActionPerformed(evt); }
        });
        panelFooter.add(btnCetak);

        getContentPane().add(panelFooter, java.awt.BorderLayout.SOUTH);

        setSize(new java.awt.Dimension(1050, 550));
    }// </editor-fold>//GEN-END:initComponents

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try { tabel.print(); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void setupTabel() {
        model = (DefaultTableModel) tabel.getModel();
        SwingUtil.styleReportTable(tabel, new Color(142, 68, 173));
        SwingUtil.makeOpaque(btnCetak);
        SwingUtil.attachPaginationRecursively(getContentPane());
    }

    private void muatData() {
        model.setRowCount(0);
        try {
            Map<String, String> namaMember = new HashMap<>();
            Map<String, String> namaKelas = new HashMap<>();
            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                    namaMember.put(r.get("id_member"), r.get("nama"));
                }
            }
            ApiClient.ApiResponse kres = ApiClient.get("/kelas");
            if (kres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(kres.body)) {
                    namaKelas.put(r.get("id_kelas"), r.get("nama_kelas"));
                }
            }

            ApiClient.ApiResponse res = ApiClient.get("/presensi_pelanggan");
            if (res.ok()) {
                int no = 1;
                int hadir = 0, izin = 0, tidakHadir = 0;
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    if (filterPanel != null && !filterPanel.inRange(r.get("tanggal"))) continue;
                    String idM = r.get("id_member");
                    String idK = r.getOrDefault("id_kelas", "");
                    String kelasLabel = idK.isEmpty() ? "Latihan Mandiri" : namaKelas.getOrDefault(idK, idK);
                    String status = r.getOrDefault("status_kehadiran", "");
                    if ("Hadir".equalsIgnoreCase(status)) hadir++;
                    else if ("Izin".equalsIgnoreCase(status)) izin++;
                    else tidakHadir++;

                    model.addRow(new Object[]{
                        no++, r.get("id_presensi"), idM,
                        namaMember.getOrDefault(idM, idM),
                        kelasLabel,
                        r.get("tanggal"), r.get("jam_checkin"), r.get("jam_checkout"),
                        status, r.getOrDefault("keterangan", "")
                    });
                }
                lblRingkasan.setText("Total: " + (no - 1)
                    + "  |  Hadir: " + hadir + "  |  Izin: " + izin
                    + "  |  Tidak Hadir: " + tidakHadir);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void tampilLaporan() {
        new LaporanPresensiPelanggan().setVisible(true);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() { new LaporanPresensiPelanggan().setVisible(true); }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JLabel lblRingkasan;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel panelFooter;
    private gym.komponen.PanelGradient panelHeader;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabel;
    // End of variables declaration//GEN-END:variables
}
