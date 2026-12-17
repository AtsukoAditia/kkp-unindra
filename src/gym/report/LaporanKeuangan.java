package gym.report;

import gym.koneksi.ApiClient;
import gym.komponen.PanelGradient;
import gym.komponen.SwingUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class LaporanKeuangan extends JFrame {

    private final DefaultTableModel model;
    private final JTable tabel;
    private final gym.komponen.PanelFilterTanggal filterPanel;
    private final JLabel lblRingkasan = new JLabel("Ringkasan Keuangan");

    public LaporanKeuangan() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Laporan Keuangan & Laba Rugi");
        setSize(1050, 580);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(39, 174, 96));
        header.setPreferredSize(new Dimension(0, 50));
        header.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));
        JLabel lblTitle = new JLabel("LAPORAN KEUANGAN (LABA RUGI) - Ikigai Fitness");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle);

        model = new DefaultTableModel(new String[]{"No", "Tanggal", "Jenis", "Kategori / Sumber", "Keterangan", "Pemasukan (Rp)", "Pengeluaran (Rp)"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        SwingUtil.styleReportTable(tabel, new Color(39, 174, 96));

        filterPanel = new gym.komponen.PanelFilterTanggal(
                this::muatData,
                () -> SwingUtil.exportTableToCsv(this, tabel, "laporan_keuangan"));

        top.add(header, BorderLayout.NORTH);
        top.add(filterPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        footer.setBackground(new Color(248, 249, 250));
        lblRingkasan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        footer.add(lblRingkasan);

        JButton btnExport = new JButton("Export Excel (CSV)");
        btnExport.setBackground(new Color(52, 152, 219));
        btnExport.setForeground(Color.WHITE);
        btnExport.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnExport.setPreferredSize(new Dimension(150, 35));
        btnExport.addActionListener(e -> SwingUtil.exportTableToCsv(this, tabel, "laporan_keuangan"));

        JButton btnCetak = new JButton("Cetak Laporan");
        btnCetak.setBackground(new Color(39, 174, 96));
        btnCetak.setForeground(Color.WHITE);
        btnCetak.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnCetak.setPreferredSize(new Dimension(150, 35));
        btnCetak.addActionListener(e -> { try { tabel.print(); } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); } });

        SwingUtil.makeOpaque(btnExport, btnCetak);
        footer.add(btnExport);
        footer.add(btnCetak);
        add(footer, BorderLayout.SOUTH);
        SwingUtil.attachPaginationRecursively(getContentPane());

        muatData();
    }

    private boolean inRange(String tgl, String dari, String sampai) {
        return filterPanel == null || filterPanel.inRange(tgl);
    }

    private void muatData() {
        model.setRowCount(0);
        String dari = "", sampai = "";
        NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
        long totalMasuk = 0, totalKeluar = 0;
        int no = 1;
        try {
            ApiClient.ApiResponse bres = ApiClient.get("/billing");
            if (bres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(bres.body)) {
                    if (!"Lunas".equalsIgnoreCase(r.get("status_bayar"))) continue;
                    String tgl = r.getOrDefault("tanggal_bayar", "");
                    if (!inRange(tgl, dari, sampai)) continue;
                    long jml = Long.parseLong(r.getOrDefault("jumlah_bayar", "0"));
                    totalMasuk += jml;
                    model.addRow(new Object[]{no++, tgl, "Pemasukan", "Billing Membership", r.get("id_billing") + " (" + r.get("metode_bayar") + ")", "Rp " + nf.format(jml), "-"});
                }
            }
            ApiClient.ApiResponse jres = ApiClient.get("/penjualan");
            if (jres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(jres.body)) {
                    String tgl = r.getOrDefault("tanggal", "");
                    if (!inRange(tgl, dari, sampai)) continue;
                    long jml = Long.parseLong(r.getOrDefault("total_harga", "0"));
                    totalMasuk += jml;
                    model.addRow(new Object[]{no++, tgl, "Pemasukan", "Penjualan Produk", r.get("id_penjualan") + " (Qty " + r.get("qty") + ")", "Rp " + nf.format(jml), "-"});
                }
            }
            ApiClient.ApiResponse pres = ApiClient.get("/pengeluaran");
            if (pres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(pres.body)) {
                    String tgl = r.getOrDefault("tanggal", "");
                    if (!inRange(tgl, dari, sampai)) continue;
                    long jml = Long.parseLong(r.getOrDefault("jumlah", "0"));
                    totalKeluar += jml;
                    model.addRow(new Object[]{no++, tgl, "Pengeluaran", r.get("kategori"), r.get("deskripsi"), "-", "Rp " + nf.format(jml)});
                }
            }
            long laba = totalMasuk - totalKeluar;
            lblRingkasan.setText("Pemasukan: Rp " + nf.format(totalMasuk)
                + "  |  Pengeluaran: Rp " + nf.format(totalKeluar)
                + "  |  Laba Bersih: Rp " + nf.format(laba));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
