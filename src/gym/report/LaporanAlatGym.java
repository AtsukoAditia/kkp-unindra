package gym.report;

import gym.koneksi.ApiClient;
import gym.komponen.PanelGradient;
import gym.komponen.SwingUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LaporanAlatGym extends JFrame {

    private final DefaultTableModel model;
    private final JTable tabel;
    private final JLabel lblRingkasan = new JLabel("Total Alat: 0");

    public LaporanAlatGym() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Laporan Inventaris & Kondisi Alat Gym");
        setSize(980, 540);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(52, 73, 94));
        header.setPreferredSize(new Dimension(0, 50));
        header.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));
        JLabel lblTitle = new JLabel("LAPORAN INVENTARIS & KONDISI ALAT GYM - Ikigai Fitness");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"No", "ID Alat", "Nama Alat", "Kategori", "Kondisi", "Tgl Beli", "Catatan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        SwingUtil.styleReportTable(tabel, new Color(52, 73, 94));
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        footer.setBackground(new Color(248, 249, 250));
        lblRingkasan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        footer.add(lblRingkasan);

        JButton btnExport = new JButton("Export Excel (CSV)");
        btnExport.setBackground(new Color(39, 174, 96));
        btnExport.setForeground(Color.WHITE);
        btnExport.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnExport.setPreferredSize(new Dimension(150, 35));
        btnExport.addActionListener(e -> SwingUtil.exportTableToCsv(this, tabel, "laporan_alat_gym"));

        JButton btnCetak = new JButton("Cetak Laporan");
        btnCetak.setBackground(new Color(52, 73, 94));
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

    private void muatData() {
        try {
            ApiClient.ApiResponse res = ApiClient.get("/alat");
            if (!res.ok()) return;
            int no = 1, baik = 0, servis = 0, rusak = 0;
            for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                String k = r.getOrDefault("kondisi", "");
                if ("Baik".equalsIgnoreCase(k)) baik++;
                else if ("Perlu Servis".equalsIgnoreCase(k)) servis++;
                else rusak++;
                model.addRow(new Object[]{no++, r.get("id_alat"), r.get("nama_alat"), r.get("kategori"), k, r.get("tanggal_beli"), r.getOrDefault("catatan", "")});
            }
            lblRingkasan.setText("Total: " + (no - 1) + "  |  Baik: " + baik + "  |  Perlu Servis: " + servis + "  |  Rusak: " + rusak);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
