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

public class LaporanPembayaran extends javax.swing.JFrame {

    private DefaultTableModel model;
    private gym.komponen.PanelFilterTanggal filterPanel;

    public LaporanPembayaran() {
        initComponents();
        panelHeader.setColorStart(new Color(230, 126, 34));
        setLocationRelativeTo(null);
        setupTabel();
        filterPanel = new gym.komponen.PanelFilterTanggal(
                this::muatData,
                () -> SwingUtil.exportTableToCsv(this, tabel, "laporan_pembayaran"));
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
        setTitle("Laporan Data Pembayaran");
        getContentPane().setLayout(new java.awt.BorderLayout());

        panelHeader.setPreferredSize(new java.awt.Dimension(0, 50));
        panelHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 12));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("LAPORAN DATA PEMBAYARAN - Ikigai Fitness");
        panelHeader.add(lblTitle);

        getContentPane().add(panelHeader, java.awt.BorderLayout.NORTH);

        tabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"No", "ID Billing", "Nama Member", "Paket", "Trainer", "Tgl Bayar", "Jumlah Bayar", "Metode", "Status"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        panelFooter.setBackground(new java.awt.Color(248, 249, 250));
        panelFooter.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 8));

        lblRingkasan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblRingkasan.setForeground(new java.awt.Color(44, 62, 80));
        lblRingkasan.setText("Total Transaksi: 0");
        panelFooter.add(lblRingkasan);

        btnCetak.setBackground(new java.awt.Color(230, 126, 34));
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
        SwingUtil.styleReportTable(tabel, new Color(230, 126, 34));
        SwingUtil.makeOpaque(btnCetak);
        SwingUtil.attachPaginationRecursively(getContentPane());
    }

    private void muatData() {
        model.setRowCount(0);
        try {
            Map<String, String> namaMember = new HashMap<>();
            Map<String, String> namaPaket = new HashMap<>();
            Map<String, String> namaTrainer = new HashMap<>();

            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) namaMember.put(r.get("id_member"), r.get("nama"));
            ApiClient.ApiResponse pres = ApiClient.get("/paket");
            if (pres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(pres.body)) namaPaket.put(r.get("id_paket"), r.get("nama_paket"));
            ApiClient.ApiResponse tres = ApiClient.get("/trainer");
            if (tres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(tres.body)) namaTrainer.put(r.get("id_trainer"), r.get("nama"));

            ApiClient.ApiResponse res = ApiClient.get("/billing");
            if (res.ok()) {
                NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
                int no = 1;
                long totalLunas = 0;
                long totalPiutang = 0;
                int count = 0;
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    if (filterPanel != null && !filterPanel.inRange(r.get("tanggal_bayar"))) continue;
                    String idM = r.get("id_member");
                    String idP = r.get("id_paket");
                    String idT = r.getOrDefault("id_trainer", "");
                    String trainerStr = idT.isEmpty() ? "-" : namaTrainer.getOrDefault(idT, idT);
                    long jumlah = 0;
                    try { jumlah = Long.parseLong(r.getOrDefault("jumlah_bayar", "0")); } catch (NumberFormatException ignored) {}
                    String status = r.getOrDefault("status_bayar", "");
                    if ("Lunas".equalsIgnoreCase(status)) totalLunas += jumlah;
                    else totalPiutang += jumlah;
                    count++;
                    model.addRow(new Object[]{
                        no++, r.get("id_billing"),
                        namaMember.getOrDefault(idM, idM),
                        namaPaket.getOrDefault(idP, idP),
                        trainerStr,
                        r.get("tanggal_bayar"),
                        "Rp " + nf.format(jumlah),
                        r.get("metode_bayar"),
                        status
                    });
                }
                lblRingkasan.setText("Total Transaksi: " + count
                    + "  |  Lunas: Rp " + nf.format(totalLunas)
                    + "  |  Belum Lunas: Rp " + nf.format(totalPiutang));
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void tampilLaporan() {
        new LaporanPembayaran().setVisible(true);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() { new LaporanPembayaran().setVisible(true); }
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
