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
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LaporanKomisiTrainer extends JFrame {

    private static final long KOMISI_PER_KELAS = 75000L;
    private static final long KOMISI_PER_SESI_PT = 100000L;

    private final DefaultTableModel model;
    private final JTable tabel;
    private final JLabel lblRingkasan = new JLabel("Total Komisi: Rp 0");

    public LaporanKomisiTrainer() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Laporan Komisi Personal Trainer");
        setSize(980, 540);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(243, 156, 18));
        header.setPreferredSize(new Dimension(0, 50));
        header.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));
        JLabel lblTitle = new JLabel("LAPORAN KOMISI PERSONAL TRAINER - Ikigai Fitness");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"No", "ID Trainer", "Nama Trainer", "Spesialisasi", "Jml Kelas", "Jml Paket PT", "Estimasi Komisi"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        SwingUtil.styleReportTable(tabel, new Color(243, 156, 18));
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
        btnExport.addActionListener(e -> SwingUtil.exportTableToCsv(this, tabel, "laporan_komisi_trainer"));

        JButton btnCetak = new JButton("Cetak Laporan");
        btnCetak.setBackground(new Color(243, 156, 18));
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
            Map<String, Integer> kelasMap = new HashMap<>(), sesiMap = new HashMap<>();
            ApiClient.ApiResponse jres = ApiClient.get("/jadwal");
            if (jres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(jres.body)) {
                if (r.get("id_trainer") != null) kelasMap.merge(r.get("id_trainer"), 1, Integer::sum);
            }
            ApiClient.ApiResponse sres = ApiClient.get("/sesi_pt");
            if (sres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(sres.body)) {
                if (r.get("id_trainer") != null) sesiMap.merge(r.get("id_trainer"), 1, Integer::sum);
            }

            NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
            ApiClient.ApiResponse tres = ApiClient.get("/trainer");
            if (!tres.ok()) return;
            int no = 1;
            long grandTotal = 0;
            for (Map<String, String> r : ApiClient.parseDataArray(tres.body)) {
                String idT = r.get("id_trainer");
                int jK = kelasMap.getOrDefault(idT, 0);
                int jS = sesiMap.getOrDefault(idT, 0);
                long komisi = (jK * KOMISI_PER_KELAS) + (jS * KOMISI_PER_SESI_PT);
                grandTotal += komisi;
                model.addRow(new Object[]{no++, idT, r.get("nama"), r.get("spesialisasi"), jK, jS, "Rp " + nf.format(komisi)});
            }
            lblRingkasan.setText("Tarif: Rp 75.000/kelas & Rp 100.000/sesi PT  |  Total Komisi: Rp " + nf.format(grandTotal));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
