package gym.komponen;

import gym.koneksi.ApiClient;
import gym.koneksi.SessionUser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/**
 * Dashboard ringkasan Ikigai Fitness dengan KPI, pengingat expired, alert alat/stok, dan transaksi terbaru.
 */
public class PanelDashboard extends JPanel {

    private final JLabel lblWelcome = new JLabel("Selamat Datang di Ikigai Fitness");
    private final JLabel lblSub = new JLabel("Ringkasan operasional, pengingat membership, keuangan, dan inventaris");
    private final JButton btnRefresh = new JButton("Refresh Data");

    private final JLabel valMember = new JLabel("...");
    private final JLabel valTrainerKaryawan = new JLabel("...");
    private final JLabel valMembership = new JLabel("...");
    private final JLabel valKeuangan = new JLabel("...");
    private final JLabel valAlat = new JLabel("...");
    private final JLabel valStokPresensi = new JLabel("...");

    private final DefaultTableModel modelExpired;
    private final DefaultTableModel modelAlert;
    private final DefaultTableModel modelBilling;

    public PanelDashboard(String namaAdmin) {
        setLayout(new BorderLayout(0, 14));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 14, 20));

        JPanel topBar = new JPanel(new BorderLayout(12, 0));
        topBar.setOpaque(false);

        JPanel leftBrand = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        leftBrand.setOpaque(false);
        ImageIcon badgeIcon = SwingUtil.loadScaledIcon("/gym/assets/logo_green_square.png", 52, 52);
        if (badgeIcon != null) {
            leftBrand.add(new JLabel(badgeIcon));
        }

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);
        lblWelcome.setText("Selamat Datang, " + (namaAdmin != null ? namaAdmin : "Admin") + " (" + SessionUser.getRole() + ")");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 21));
        lblWelcome.setForeground(new Color(44, 62, 80));
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(127, 140, 141));
        titleBox.add(lblWelcome);
        titleBox.add(lblSub);
        leftBrand.add(titleBox);
        topBar.add(leftBrand, BorderLayout.WEST);

        JPanel quickBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 8));
        quickBar.setOpaque(false);

        btnRefresh.setBackground(new Color(44, 62, 80));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.addActionListener(e -> refreshData());
        SwingUtil.makeOpaque(btnRefresh);

        quickBar.add(btnRefresh);
        topBar.add(quickBar, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 14));
        centerPanel.setOpaque(false);

        JPanel cardsGrid = new JPanel(new GridLayout(2, 3, 14, 14));
        cardsGrid.setOpaque(false);
        cardsGrid.setPreferredSize(new Dimension(0, 185));

        cardsGrid.add(createCard("TOTAL PELANGGAN", valMember, "Member terdaftar", new Color(52, 152, 219)));
        cardsGrid.add(createCard("PELATIH & KARYAWAN", valTrainerKaryawan, "Trainer aktif / Karyawan aktif", new Color(243, 156, 18)));
        cardsGrid.add(createCard("MEMBERSHIP AKTIF / H-7", valMembership, "Aktif / Akan expired <= 7 hari", new Color(46, 204, 113)));
        cardsGrid.add(createCard("LABA BERSIH", valKeuangan, "Billing + Produk - Pengeluaran", new Color(230, 126, 34)));
        cardsGrid.add(createCard("ALAT GYM", valAlat, "Total alat / Perlu servis & rusak", new Color(155, 89, 182)));
        cardsGrid.add(createCard("STOK TIPIS & PRESENSI", valStokPresensi, "Produk stok <= 5 / Total presensi", new Color(22, 160, 133)));

        centerPanel.add(cardsGrid, BorderLayout.NORTH);

        JPanel tablesGrid = new JPanel(new GridLayout(1, 3, 12, 0));
        tablesGrid.setOpaque(false);

        modelExpired = new DefaultTableModel(new String[]{"Member", "Paket", "Tgl Expired", "Keterangan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblExpired = new JTable(modelExpired);
        SwingUtil.styleReportTable(tblExpired, new Color(231, 76, 60));

        modelAlert = new DefaultTableModel(new String[]{"Jenis", "Nama Item", "Info / Kondisi"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblAlert = new JTable(modelAlert);
        SwingUtil.styleReportTable(tblAlert, new Color(243, 156, 18));

        modelBilling = new DefaultTableModel(new String[]{"ID", "Member", "Jumlah", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblBilling = new JTable(modelBilling);
        SwingUtil.styleReportTable(tblBilling, new Color(46, 204, 113));

        tablesGrid.add(wrapTable("Pengingat Membership (H-7 / Expired)", tblExpired, new Color(231, 76, 60)));
        tablesGrid.add(wrapTable("Alert Alat Rusak & Stok Tipis", tblAlert, new Color(243, 156, 18)));
        tablesGrid.add(wrapTable("Pembayaran Terbaru", tblBilling, new Color(46, 204, 113)));

        centerPanel.add(tablesGrid, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        ImageIcon wordmark = SwingUtil.loadScaledIcon("/gym/assets/logo_wordmark_transparent.png", 150, 38);
        if (wordmark != null) {
            JPanel footerBrand = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
            footerBrand.setOpaque(false);
            footerBrand.add(new JLabel(wordmark));
            add(footerBrand, BorderLayout.SOUTH);
        }

        refreshData();
    }

    private JPanel createCard(String title, JLabel valueLabel, String footer, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 4));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, accent),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblTitle.setForeground(new Color(127, 140, 141));
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(new Color(44, 62, 80));
        JLabel lblFoot = new JLabel(footer);
        lblFoot.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFoot.setForeground(new Color(149, 165, 166));
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(lblFoot, BorderLayout.SOUTH);
        return card;
    }

    private JPanel wrapTable(String title, JTable table, Color accent) {
        JPanel box = new JPanel(new BorderLayout(0, 6));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, accent),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(44, 62, 80));
        box.add(lbl, BorderLayout.NORTH);
        box.add(new JScrollPane(table), BorderLayout.CENTER);
        return box;
    }

    public final void refreshData() {
        btnRefresh.setEnabled(false);
        new SwingWorker<Void, Void>() {
            int cMember, cTrainerAktif, cKaryawanAktif, cMemberAktif, cSegeraHabis, cAlatTotal, cAlatServis, cStokTipis, cPresensi;
            long totalMasuk, totalKeluar;
            final List<Object[]> expiredRows = new ArrayList<>();
            final List<Object[]> alertRows = new ArrayList<>();
            List<Map<String, String>> billingRows;
            final Map<String, String> namaMember = new HashMap<>();
            final Map<String, String> namaPaket = new HashMap<>();

            @Override
            protected Void doInBackground() {
                try {
                    ApiClient.ApiResponse rMem = ApiClient.get("/member");
                    if (rMem.ok()) {
                        List<Map<String, String>> list = ApiClient.parseDataArray(rMem.body);
                        cMember = list.size();
                        for (Map<String, String> r : list) namaMember.put(r.get("id_member"), r.get("nama"));
                    }
                    ApiClient.ApiResponse rTr = ApiClient.get("/trainer");
                    if (rTr.ok()) for (Map<String, String> r : ApiClient.parseDataArray(rTr.body)) {
                        if ("Aktif".equalsIgnoreCase(r.get("status"))) cTrainerAktif++;
                    }
                    ApiClient.ApiResponse rKar = ApiClient.get("/karyawan");
                    if (rKar.ok()) for (Map<String, String> r : ApiClient.parseDataArray(rKar.body)) {
                        if ("Aktif".equalsIgnoreCase(r.get("status"))) cKaryawanAktif++;
                    }
                    ApiClient.ApiResponse rPak = ApiClient.get("/paket");
                    if (rPak.ok()) for (Map<String, String> r : ApiClient.parseDataArray(rPak.body)) {
                        namaPaket.put(r.get("id_paket"), r.get("nama_paket"));
                    }
                    LocalDate today = LocalDate.now();
                    ApiClient.ApiResponse rPend = ApiClient.get("/pendaftaran");
                    if (rPend.ok()) {
                        for (Map<String, String> r : ApiClient.parseDataArray(rPend.body)) {
                            String st = r.getOrDefault("status", "");
                            if ("Aktif".equalsIgnoreCase(st)) cMemberAktif++;
                            String expStr = r.getOrDefault("tanggal_expired", "");
                            String nmM = namaMember.getOrDefault(r.get("id_member"), r.get("id_member"));
                            String nmP = namaPaket.getOrDefault(r.get("id_paket"), r.get("id_paket"));
                            try {
                                LocalDate exp = LocalDate.parse(expStr);
                                long diff = ChronoUnit.DAYS.between(today, exp);
                                if (diff < 0 || "Expired".equalsIgnoreCase(st)) {
                                    expiredRows.add(new Object[]{nmM, nmP, expStr, "Sudah Expired"});
                                } else if (diff <= 7) {
                                    cSegeraHabis++;
                                    expiredRows.add(new Object[]{nmM, nmP, expStr, "Sisa " + diff + " hari"});
                                }
                            } catch (Exception ignored) {
                                if ("Expired".equalsIgnoreCase(st)) expiredRows.add(new Object[]{nmM, nmP, expStr, "Expired"});
                            }
                        }
                    }
                    ApiClient.ApiResponse rBil = ApiClient.get("/billing");
                    if (rBil.ok()) {
                        billingRows = ApiClient.parseDataArray(rBil.body);
                        for (Map<String, String> r : billingRows) {
                            if ("Lunas".equalsIgnoreCase(r.get("status_bayar"))) {
                                try { totalMasuk += Long.parseLong(r.getOrDefault("jumlah_bayar", "0")); } catch (Exception ignored) {}
                            }
                        }
                    }
                    ApiClient.ApiResponse rJual = ApiClient.get("/penjualan");
                    if (rJual.ok()) for (Map<String, String> r : ApiClient.parseDataArray(rJual.body)) {
                        try { totalMasuk += Long.parseLong(r.getOrDefault("total_harga", "0")); } catch (Exception ignored) {}
                    }
                    ApiClient.ApiResponse rOut = ApiClient.get("/pengeluaran");
                    if (rOut.ok()) for (Map<String, String> r : ApiClient.parseDataArray(rOut.body)) {
                        try { totalKeluar += Long.parseLong(r.getOrDefault("jumlah", "0")); } catch (Exception ignored) {}
                    }
                    ApiClient.ApiResponse rAlat = ApiClient.get("/alat");
                    if (rAlat.ok()) {
                        for (Map<String, String> r : ApiClient.parseDataArray(rAlat.body)) {
                            cAlatTotal++;
                            String k = r.getOrDefault("kondisi", "");
                            if (!"Baik".equalsIgnoreCase(k)) {
                                cAlatServis++;
                                alertRows.add(new Object[]{"Alat Gym", r.get("nama_alat"), k});
                            }
                        }
                    }
                    ApiClient.ApiResponse rProd = ApiClient.get("/produk");
                    if (rProd.ok()) {
                        for (Map<String, String> r : ApiClient.parseDataArray(rProd.body)) {
                            int stok = 0;
                            try { stok = Integer.parseInt(r.getOrDefault("stok", "0")); } catch (Exception ignored) {}
                            if (stok <= 5) {
                                cStokTipis++;
                                alertRows.add(new Object[]{"Stok Produk", r.get("nama_produk"), "Sisa " + stok});
                            }
                        }
                    }
                    ApiClient.ApiResponse rPP = ApiClient.get("/presensi_pelanggan");
                    if (rPP.ok()) cPresensi += ApiClient.parseDataArray(rPP.body).size();
                    ApiClient.ApiResponse rPK = ApiClient.get("/presensi_karyawan");
                    if (rPK.ok()) cPresensi += ApiClient.parseDataArray(rPK.body).size();
                } catch (Exception ignored) {}
                return null;
            }

            @Override
            protected void done() {
                NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
                valMember.setText(String.valueOf(cMember));
                valTrainerKaryawan.setText(cTrainerAktif + " / " + cKaryawanAktif);
                valMembership.setText(cMemberAktif + " / " + cSegeraHabis);
                valKeuangan.setText("Rp " + nf.format(totalMasuk - totalKeluar));
                valAlat.setText(cAlatTotal + " / " + cAlatServis);
                valStokPresensi.setText(cStokTipis + " / " + cPresensi);

                modelExpired.setRowCount(0);
                for (Object[] row : expiredRows) modelExpired.addRow(row);

                modelAlert.setRowCount(0);
                for (Object[] row : alertRows) modelAlert.addRow(row);

                modelBilling.setRowCount(0);
                if (billingRows != null) {
                    int limit = Math.min(billingRows.size(), 8);
                    for (int i = 0; i < limit; i++) {
                        Map<String, String> r = billingRows.get(i);
                        long jml = 0;
                        try { jml = Long.parseLong(r.getOrDefault("jumlah_bayar", "0")); } catch (Exception ignored) {}
                        modelBilling.addRow(new Object[]{
                            r.get("id_billing"),
                            namaMember.getOrDefault(r.get("id_member"), r.get("id_member")),
                            "Rp " + nf.format(jml),
                            r.get("status_bayar")
                        });
                    }
                }
                btnRefresh.setEnabled(true);
            }
        }.execute();
    }
}
