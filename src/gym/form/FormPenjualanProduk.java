package gym.form;

import gym.koneksi.ApiClient;
import gym.komponen.PanelGradient;
import gym.komponen.SwingUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormPenjualanProduk extends JInternalFrame {

    private final DefaultTableModel modelJual;
    private final DefaultTableModel modelProduk;

    private final JTextField txtIdJual = new JTextField();
    private final JComboBox<String> cmbMember = new JComboBox<>();
    private final JComboBox<String> cmbProduk = new JComboBox<>();
    private final JTextField txtTglJual = new JTextField(LocalDate.now().toString());
    private final JTextField txtQty = new JTextField("1");
    private final JTextField txtTotal = new JTextField("0");
    private final JComboBox<String> cmbMetode = new JComboBox<>(new String[]{"Cash", "Transfer", "E-Wallet"});

    private final JTextField txtIdProduk = new JTextField();
    private final JTextField txtNamaProduk = new JTextField();
    private final JTextField txtKategori = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtStok = new JTextField();

    private final Map<String, Integer> hargaMap = new HashMap<>();

    public FormPenjualanProduk() {
        setClosable(true); setIconifiable(true); setMaximizable(true); setResizable(true);
        setTitle("POS Penjualan & Stok Produk");
        setSize(980, 580);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(46, 204, 113));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("POS Penjualan Produk, Suplemen & Merchandise");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 450, 26);
        header.add(lblH);
        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Tab 1: Kasir Penjualan
        JPanel pJual = new JPanel(new BorderLayout(0, 8));
        JPanel pInJual = new JPanel(null);
        pInJual.setBackground(Color.WHITE);
        pInJual.setPreferredSize(new java.awt.Dimension(0, 185));

        addLbl(pInJual, "ID Penjualan", 20, 16); txtIdJual.setBounds(130, 14, 150, 28); pInJual.add(txtIdJual);
        addLbl(pInJual, "Member (Ops.)", 20, 50); cmbMember.setBounds(130, 48, 270, 28); pInJual.add(cmbMember);
        addLbl(pInJual, "Produk", 20, 84); cmbProduk.setBounds(130, 82, 270, 28); pInJual.add(cmbProduk);
        addLbl(pInJual, "Tanggal", 20, 118); txtTglJual.setBounds(130, 116, 150, 28); pInJual.add(txtTglJual);

        addLbl(pInJual, "Qty", 440, 16); txtQty.setBounds(540, 14, 80, 28); pInJual.add(txtQty);
        addLbl(pInJual, "Total (Rp)", 440, 50); txtTotal.setBounds(540, 48, 150, 28); pInJual.add(txtTotal);
        addLbl(pInJual, "Metode", 440, 84); cmbMetode.setBounds(540, 82, 150, 28); pInJual.add(cmbMetode);

        JButton bHitung = makeBtn("Hitung", new Color(52, 152, 219), 635, 14);
        JButton bSimpanJ = makeBtn("Bayar & Simpan", new Color(46, 204, 113), 440, 125);
        JButton bHapusJ = makeBtn("Hapus", new Color(192, 57, 43), 580, 125);
        bSimpanJ.setSize(130, 32);
        pInJual.add(bHitung); pInJual.add(bSimpanJ); pInJual.add(bHapusJ);

        modelJual = new DefaultTableModel(new String[]{"ID Penjualan", "Member", "Produk", "Tanggal", "Qty", "Total (Rp)", "Metode"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblJual = new JTable(modelJual);
        SwingUtil.styleReportTable(tblJual, new Color(46, 204, 113));
        tblJual.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tblJual.getSelectedRow();
                if (r >= 0) txtIdJual.setText(modelJual.getValueAt(r, 0).toString());
            }
        });
        bHitung.addActionListener(e -> hitungTotal());
        cmbProduk.addActionListener(e -> hitungTotal());
        bSimpanJ.addActionListener(e -> simpanPenjualan());
        bHapusJ.addActionListener(e -> hapusRow("/penjualan/", txtIdJual.getText().trim()));

        pJual.add(pInJual, BorderLayout.NORTH);
        pJual.add(new JScrollPane(tblJual), BorderLayout.CENTER);
        tabs.addTab("Transaksi Penjualan", pJual);

        // Tab 2: Master Produk
        JPanel pProd = new JPanel(new BorderLayout(0, 8));
        JPanel pInProd = new JPanel(null);
        pInProd.setBackground(Color.WHITE);
        pInProd.setPreferredSize(new java.awt.Dimension(0, 180));

        addLbl(pInProd, "ID Produk", 20, 16); txtIdProduk.setBounds(130, 14, 150, 28); pInProd.add(txtIdProduk);
        addLbl(pInProd, "Nama Produk", 20, 50); txtNamaProduk.setBounds(130, 48, 250, 28); pInProd.add(txtNamaProduk);
        addLbl(pInProd, "Kategori", 20, 84); txtKategori.setBounds(130, 82, 180, 28); pInProd.add(txtKategori);
        addLbl(pInProd, "Harga (Rp)", 430, 16); txtHarga.setBounds(530, 14, 140, 28); pInProd.add(txtHarga);
        addLbl(pInProd, "Stok", 430, 50); txtStok.setBounds(530, 48, 100, 28); pInProd.add(txtStok);

        JButton pSimpan = makeBtn("Simpan", new Color(46, 204, 113), 430, 100);
        JButton pEdit = makeBtn("Edit", new Color(41, 128, 185), 545, 100);
        JButton pHapus = makeBtn("Hapus", new Color(192, 57, 43), 660, 100);
        pInProd.add(pSimpan); pInProd.add(pEdit); pInProd.add(pHapus);

        modelProduk = new DefaultTableModel(new String[]{"ID Produk", "Nama Produk", "Kategori", "Harga (Rp)", "Stok"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblProd = new JTable(modelProduk);
        SwingUtil.styleReportTable(tblProd, new Color(52, 152, 219));
        tblProd.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tblProd.getSelectedRow();
                if (r < 0) return;
                txtIdProduk.setText(modelProduk.getValueAt(r, 0).toString());
                txtNamaProduk.setText(modelProduk.getValueAt(r, 1).toString());
                txtKategori.setText(modelProduk.getValueAt(r, 2).toString());
                txtHarga.setText(modelProduk.getValueAt(r, 3).toString());
                txtStok.setText(modelProduk.getValueAt(r, 4).toString());
            }
        });
        pSimpan.addActionListener(e -> saveProduk(false));
        pEdit.addActionListener(e -> saveProduk(true));
        pHapus.addActionListener(e -> hapusRow("/produk/", txtIdProduk.getText().trim()));

        pProd.add(pInProd, BorderLayout.NORTH);
        pProd.add(new JScrollPane(tblProd), BorderLayout.CENTER);
        tabs.addTab("Master Produk & Stok", pProd);

        add(tabs, BorderLayout.CENTER);
        muatData();
    }

    private void addLbl(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(44, 62, 80));
        l.setBounds(x, y, 105, 25);
        p.add(l);
    }

    private JButton makeBtn(String t, Color bg, int x, int y) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBounds(x, y, 105, 32);
        SwingUtil.makeOpaque(b);
        return b;
    }

    private void hitungTotal() {
        Object sel = cmbProduk.getSelectedItem();
        if (sel == null) return;
        String idP = sel.toString().split(" - ")[0].trim();
        int harga = hargaMap.getOrDefault(idP, 0);
        int qty = 1;
        try { qty = Math.max(1, Integer.parseInt(txtQty.getText().trim())); } catch (Exception ignored) {}
        txtTotal.setText(String.valueOf(harga * qty));
    }

    private void muatData() {
        modelJual.setRowCount(0);
        modelProduk.setRowCount(0);
        cmbMember.removeAllItems();
        cmbMember.addItem("- (Umum / Non-Member)");
        cmbProduk.removeAllItems();
        hargaMap.clear();
        try {
            Map<String, String> nmMember = new HashMap<>(), nmProduk = new HashMap<>();
            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                nmMember.put(r.get("id_member"), r.get("nama"));
                cmbMember.addItem(r.get("id_member") + " - " + r.get("nama"));
            }
            ApiClient.ApiResponse pres = ApiClient.get("/produk");
            if (pres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(pres.body)) {
                String idP = r.get("id_produk"), nm = r.get("nama_produk");
                int h = 0; try { h = Integer.parseInt(r.getOrDefault("harga", "0")); } catch (Exception ignored) {}
                hargaMap.put(idP, h);
                nmProduk.put(idP, nm);
                cmbProduk.addItem(idP + " - " + nm);
                modelProduk.addRow(new Object[]{idP, nm, r.get("kategori"), h, r.get("stok")});
            }
            ApiClient.ApiResponse jres = ApiClient.get("/penjualan");
            if (jres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(jres.body)) {
                String idM = r.getOrDefault("id_member", "");
                String idP = r.get("id_produk");
                modelJual.addRow(new Object[]{
                    r.get("id_penjualan"),
                    idM.isEmpty() ? "Umum" : nmMember.getOrDefault(idM, idM),
                    nmProduk.getOrDefault(idP, idP),
                    r.get("tanggal"), r.get("qty"), r.get("total_harga"), r.get("metode_bayar")
                });
            }
            hitungTotal();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void simpanPenjualan() {
        String id = txtIdJual.getText().trim();
        if (id.isEmpty() || cmbProduk.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "ID Penjualan dan Produk wajib diisi!"); return;
        }
        hitungTotal();
        String memStr = cmbMember.getSelectedItem() != null ? cmbMember.getSelectedItem().toString() : "";
        String idM = memStr.startsWith("- ") ? null : memStr.split(" - ")[0].trim();
        String idP = cmbProduk.getSelectedItem().toString().split(" - ")[0].trim();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_penjualan", id);
        m.put("id_member", idM);
        m.put("id_produk", idP);
        m.put("tanggal", txtTglJual.getText().trim());
        m.put("qty", txtQty.getText().trim());
        m.put("total_harga", txtTotal.getText().trim());
        m.put("metode_bayar", cmbMetode.getSelectedItem().toString());
        try {
            ApiClient.ApiResponse res = ApiClient.post("/penjualan", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Penjualan tersimpan & stok diperbarui!"); txtIdJual.setText(""); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void saveProduk(boolean isEdit) {
        String id = txtIdProduk.getText().trim();
        if (id.isEmpty() || txtNamaProduk.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "ID & Nama Produk wajib diisi!"); return; }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_produk", id);
        m.put("nama_produk", txtNamaProduk.getText().trim());
        m.put("kategori", txtKategori.getText().trim());
        m.put("harga", txtHarga.getText().trim());
        m.put("stok", txtStok.getText().trim());
        try {
            ApiClient.ApiResponse res = isEdit
                ? ApiClient.put("/produk/" + ApiClient.encodePath(id), ApiClient.buildJson(m))
                : ApiClient.post("/produk", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data produk disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void hapusRow(String prefix, String id) {
        if (id.isEmpty()) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete(prefix + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data dihapus!"); muatData(); }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
