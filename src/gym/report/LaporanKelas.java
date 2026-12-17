package gym.report;

import gym.koneksi.ApiClient;
import gym.komponen.SwingUtil;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LaporanKelas extends javax.swing.JFrame {

    private DefaultTableModel model;

    public LaporanKelas() {
        initComponents();
        panelHeader.setColorStart(new Color(46, 204, 113));
        setLocationRelativeTo(null);
        setupTabel();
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
        setTitle("Laporan Data Kelas Fitness");
        getContentPane().setLayout(new java.awt.BorderLayout());

        panelHeader.setPreferredSize(new java.awt.Dimension(0, 50));
        panelHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 12));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("LAPORAN DATA KELAS FITNESS - Ikigai Fitness");
        panelHeader.add(lblTitle);

        getContentPane().add(panelHeader, java.awt.BorderLayout.NORTH);

        tabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"No", "ID Kelas", "Nama Kelas", "Deskripsi", "Kapasitas (Org)", "Total Jadwal Terdaftar"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        panelFooter.setBackground(new java.awt.Color(248, 249, 250));
        panelFooter.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 8));

        lblRingkasan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblRingkasan.setForeground(new java.awt.Color(44, 62, 80));
        lblRingkasan.setText("Total Kelas: 0");
        panelFooter.add(lblRingkasan);

        btnCetak.setBackground(new java.awt.Color(46, 204, 113));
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

        setSize(new java.awt.Dimension(950, 550));
    }// </editor-fold>//GEN-END:initComponents

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try { tabel.print(); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void setupTabel() {
        model = (DefaultTableModel) tabel.getModel();
        SwingUtil.styleReportTable(tabel, new Color(46, 204, 113));
        SwingUtil.makeOpaque(btnCetak);
        SwingUtil.attachPaginationRecursively(getContentPane());
    }

    private void muatData() {
        try {
            Map<String, Integer> jadwalPerKelas = new HashMap<>();
            ApiClient.ApiResponse jres = ApiClient.get("/jadwal");
            if (jres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(jres.body)) {
                    String idK = r.get("id_kelas");
                    if (idK != null) jadwalPerKelas.merge(idK, 1, Integer::sum);
                }
            }

            ApiClient.ApiResponse res = ApiClient.get("/kelas");
            if (res.ok()) {
                int no = 1;
                int totalKelas = 0;
                int totalKapasitas = 0;
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    String idK = r.get("id_kelas");
                    int kap = 0;
                    try { kap = Integer.parseInt(r.getOrDefault("kapasitas", "0")); } catch (NumberFormatException ignored) {}
                    totalKelas++;
                    totalKapasitas += kap;
                    model.addRow(new Object[]{
                        no++, idK, r.get("nama_kelas"), r.get("deskripsi"),
                        kap, jadwalPerKelas.getOrDefault(idK, 0)
                    });
                }
                lblRingkasan.setText("Total Kelas: " + totalKelas + "  |  Total Kapasitas: " + totalKapasitas + " Orang");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void tampilLaporan() {
        new LaporanKelas().setVisible(true);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() { new LaporanKelas().setVisible(true); }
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
