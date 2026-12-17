package gym.report;

import gym.koneksi.ApiClient;
import gym.komponen.SwingUtil;
import java.awt.Color;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LaporanPaketMembership extends javax.swing.JFrame {

    private DefaultTableModel model;

    public LaporanPaketMembership() {
        initComponents();
        panelHeader.setColorStart(new Color(155, 89, 182));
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
        setTitle("Laporan Paket Keanggotaan (Membership)");
        getContentPane().setLayout(new java.awt.BorderLayout());

        panelHeader.setPreferredSize(new java.awt.Dimension(0, 50));
        panelHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 12));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("LAPORAN PAKET KEANGGOTAAN (MEMBERSHIP) - Ikigai Fitness");
        panelHeader.add(lblTitle);

        getContentPane().add(panelHeader, java.awt.BorderLayout.NORTH);

        tabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"No", "ID Paket", "Nama Paket", "Durasi (Bulan)", "Harga", "Fasilitas", "Total Pendaftar"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        panelFooter.setBackground(new java.awt.Color(248, 249, 250));
        panelFooter.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 8));

        lblRingkasan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblRingkasan.setForeground(new java.awt.Color(44, 62, 80));
        lblRingkasan.setText("Total Paket: 0");
        panelFooter.add(lblRingkasan);

        btnCetak.setBackground(new java.awt.Color(155, 89, 182));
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

        setSize(new java.awt.Dimension(1000, 550));
    }// </editor-fold>//GEN-END:initComponents

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try { tabel.print(); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void setupTabel() {
        model = (DefaultTableModel) tabel.getModel();
        SwingUtil.styleReportTable(tabel, new Color(155, 89, 182));
        SwingUtil.makeOpaque(btnCetak);
        SwingUtil.attachPaginationRecursively(getContentPane());
    }

    private void muatData() {
        try {
            Map<String, Integer> pendaftarPerPaket = new HashMap<>();
            ApiClient.ApiResponse regRes = ApiClient.get("/pendaftaran");
            if (regRes.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(regRes.body)) {
                    String idP = r.get("id_paket");
                    if (idP != null) pendaftarPerPaket.merge(idP, 1, Integer::sum);
                }
            }

            ApiClient.ApiResponse res = ApiClient.get("/paket");
            if (res.ok()) {
                NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
                int no = 1;
                int totalPaket = 0;
                int totalPendaftar = 0;
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    String idP = r.get("id_paket");
                    int harga = 0;
                    try { harga = Integer.parseInt(r.getOrDefault("harga", "0")); } catch (NumberFormatException ignored) {}
                    int count = pendaftarPerPaket.getOrDefault(idP, 0);
                    totalPaket++;
                    totalPendaftar += count;
                    model.addRow(new Object[]{
                        no++, idP, r.get("nama_paket"),
                        r.get("durasi_bulan") + " Bulan",
                        "Rp " + nf.format(harga),
                        r.get("fasilitas"),
                        count
                    });
                }
                lblRingkasan.setText("Total Paket: " + totalPaket + "  |  Total Pendaftaran: " + totalPendaftar);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void tampilLaporan() {
        new LaporanPaketMembership().setVisible(true);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() { new LaporanPaketMembership().setVisible(true); }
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
