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

public class FormAlatGym extends JInternalFrame {

    private final DefaultTableModel modelAlat;
    private final DefaultTableModel modelMaint;

    private final JTextField txtIdAlat = new JTextField();
    private final JTextField txtNamaAlat = new JTextField();
    private final JTextField txtKategori = new JTextField();
    private final JComboBox<String> cmbKondisi = new JComboBox<>(new String[]{"Baik", "Perlu Servis", "Rusak"});
    private final JTextField txtTglBeli = new JTextField(LocalDate.now().toString());
    private final JTextField txtCatatan = new JTextField();

    private final JTextField txtIdMaint = new JTextField();
    private final JComboBox<String> cmbAlatMaint = new JComboBox<>();
    private final JTextField txtTglMaint = new JTextField(LocalDate.now().toString());
    private final JTextField txtTindakan = new JTextField();
    private final JTextField txtBiaya = new JTextField("0");
    private final JTextField txtTeknisi = new JTextField();
    private final JComboBox<String> cmbStatusMaint = new JComboBox<>(new String[]{"Selesai", "Dalam Proses"});

    public FormAlatGym() {
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Inventaris & Maintenance Alat Gym");
        setSize(980, 580);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(52, 73, 94));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("Inventaris & Maintenance Alat Gym");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 420, 26);
        header.add(lblH);
        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Tab 1: Data Alat
        JPanel pAlat = new JPanel(new BorderLayout(0, 8));
        JPanel pInAlat = new JPanel(null);
        pInAlat.setBackground(Color.WHITE);
        pInAlat.setPreferredSize(new java.awt.Dimension(0, 190));

        addLbl(pInAlat, "ID Alat", 20, 18); txtIdAlat.setBounds(130, 16, 150, 28); pInAlat.add(txtIdAlat);
        addLbl(pInAlat, "Nama Alat", 20, 52); txtNamaAlat.setBounds(130, 50, 250, 28); pInAlat.add(txtNamaAlat);
        addLbl(pInAlat, "Kategori", 20, 86); txtKategori.setBounds(130, 84, 180, 28); pInAlat.add(txtKategori);
        addLbl(pInAlat, "Kondisi", 20, 120); cmbKondisi.setBounds(130, 118, 150, 28); pInAlat.add(cmbKondisi);
        addLbl(pInAlat, "Tgl Beli", 420, 18); txtTglBeli.setBounds(520, 16, 150, 28); pInAlat.add(txtTglBeli);
        addLbl(pInAlat, "Catatan", 420, 52); txtCatatan.setBounds(520, 50, 280, 28); pInAlat.add(txtCatatan);

        JButton bSimpan = makeBtn("Simpan", new Color(46, 204, 113), 420, 95);
        JButton bEdit = makeBtn("Edit", new Color(41, 128, 185), 535, 95);
        JButton bHapus = makeBtn("Hapus", new Color(192, 57, 43), 650, 95);
        JButton bReset = makeBtn("Reset", new Color(243, 156, 18), 765, 95);
        pInAlat.add(bSimpan); pInAlat.add(bEdit); pInAlat.add(bHapus); pInAlat.add(bReset);

        modelAlat = new DefaultTableModel(new String[]{"ID Alat", "Nama Alat", "Kategori", "Kondisi", "Tgl Beli", "Catatan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblAlat = new JTable(modelAlat);
        SwingUtil.styleReportTable(tblAlat, new Color(52, 73, 94));
        tblAlat.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tblAlat.getSelectedRow();
                if (r < 0) return;
                txtIdAlat.setText(modelAlat.getValueAt(r, 0).toString());
                txtNamaAlat.setText(modelAlat.getValueAt(r, 1).toString());
                txtKategori.setText(modelAlat.getValueAt(r, 2).toString());
                cmbKondisi.setSelectedItem(modelAlat.getValueAt(r, 3).toString());
                txtTglBeli.setText(modelAlat.getValueAt(r, 4).toString());
                txtCatatan.setText(modelAlat.getValueAt(r, 5).toString());
            }
        });
        bSimpan.addActionListener(e -> saveAlat(false));
        bEdit.addActionListener(e -> saveAlat(true));
        bHapus.addActionListener(e -> deleteRow("/alat/", txtIdAlat.getText().trim()));
        bReset.addActionListener(e -> { txtIdAlat.setText(""); txtNamaAlat.setText(""); txtKategori.setText(""); txtCatatan.setText(""); });

        pAlat.add(pInAlat, BorderLayout.NORTH);
        pAlat.add(new JScrollPane(tblAlat), BorderLayout.CENTER);
        tabs.addTab("Data Alat Gym", pAlat);

        // Tab 2: Maintenance
        JPanel pMaint = new JPanel(new BorderLayout(0, 8));
        JPanel pInMaint = new JPanel(null);
        pInMaint.setBackground(Color.WHITE);
        pInMaint.setPreferredSize(new java.awt.Dimension(0, 190));

        addLbl(pInMaint, "ID Maint.", 20, 18); txtIdMaint.setBounds(130, 16, 150, 28); pInMaint.add(txtIdMaint);
        addLbl(pInMaint, "Alat Gym", 20, 52); cmbAlatMaint.setBounds(130, 50, 250, 28); pInMaint.add(cmbAlatMaint);
        addLbl(pInMaint, "Tanggal", 20, 86); txtTglMaint.setBounds(130, 84, 150, 28); pInMaint.add(txtTglMaint);
        addLbl(pInMaint, "Tindakan", 20, 120); txtTindakan.setBounds(130, 118, 250, 28); pInMaint.add(txtTindakan);
        addLbl(pInMaint, "Biaya (Rp)", 420, 18); txtBiaya.setBounds(520, 16, 150, 28); pInMaint.add(txtBiaya);
        addLbl(pInMaint, "Teknisi", 420, 52); txtTeknisi.setBounds(520, 50, 200, 28); pInMaint.add(txtTeknisi);
        addLbl(pInMaint, "Status", 420, 86); cmbStatusMaint.setBounds(520, 84, 150, 28); pInMaint.add(cmbStatusMaint);

        JButton mSimpan = makeBtn("Simpan", new Color(46, 204, 113), 420, 125);
        JButton mHapus = makeBtn("Hapus", new Color(192, 57, 43), 535, 125);
        pInMaint.add(mSimpan); pInMaint.add(mHapus);

        modelMaint = new DefaultTableModel(new String[]{"ID Maint", "ID Alat", "Nama Alat", "Tanggal", "Tindakan", "Biaya", "Teknisi", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblMaint = new JTable(modelMaint);
        SwingUtil.styleReportTable(tblMaint, new Color(230, 126, 34));
        tblMaint.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tblMaint.getSelectedRow();
                if (r >= 0) txtIdMaint.setText(modelMaint.getValueAt(r, 0).toString());
            }
        });
        mSimpan.addActionListener(e -> saveMaint());
        mHapus.addActionListener(e -> deleteRow("/maintenance/", txtIdMaint.getText().trim()));

        pMaint.add(pInMaint, BorderLayout.NORTH);
        pMaint.add(new JScrollPane(tblMaint), BorderLayout.CENTER);
        tabs.addTab("Log Maintenance Alat", pMaint);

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
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBounds(x, y, 105, 32);
        SwingUtil.makeOpaque(b);
        return b;
    }

    private void muatData() {
        modelAlat.setRowCount(0);
        modelMaint.setRowCount(0);
        cmbAlatMaint.removeAllItems();
        try {
            Map<String, String> namaAlatMap = new HashMap<>();
            ApiClient.ApiResponse res = ApiClient.get("/alat");
            if (res.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    String idA = r.get("id_alat");
                    String nm = r.get("nama_alat");
                    namaAlatMap.put(idA, nm);
                    cmbAlatMaint.addItem(idA + " - " + nm);
                    modelAlat.addRow(new Object[]{idA, nm, r.get("kategori"), r.get("kondisi"), r.get("tanggal_beli"), r.getOrDefault("catatan", "")});
                }
            }
            ApiClient.ApiResponse mres = ApiClient.get("/maintenance");
            if (mres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                    String idA = r.get("id_alat");
                    modelMaint.addRow(new Object[]{r.get("id_maintenance"), idA, namaAlatMap.getOrDefault(idA, idA),
                        r.get("tanggal"), r.get("tindakan"), r.get("biaya"), r.get("teknisi"), r.get("status")});
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void saveAlat(boolean isEdit) {
        String id = txtIdAlat.getText().trim();
        if (id.isEmpty() || txtNamaAlat.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID dan Nama Alat harus diisi!"); return;
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_alat", id);
        m.put("nama_alat", txtNamaAlat.getText().trim());
        m.put("kategori", txtKategori.getText().trim());
        m.put("kondisi", cmbKondisi.getSelectedItem().toString());
        m.put("tanggal_beli", txtTglBeli.getText().trim());
        m.put("catatan", txtCatatan.getText().trim());
        try {
            ApiClient.ApiResponse res = isEdit
                ? ApiClient.put("/alat/" + ApiClient.encodePath(id), ApiClient.buildJson(m))
                : ApiClient.post("/alat", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data alat disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void saveMaint() {
        String id = txtIdMaint.getText().trim();
        Object sel = cmbAlatMaint.getSelectedItem();
        if (id.isEmpty() || sel == null) {
            JOptionPane.showMessageDialog(this, "ID Maintenance dan Alat harus diisi!"); return;
        }
        String idAlat = sel.toString().split(" - ")[0].trim();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_maintenance", id);
        m.put("id_alat", idAlat);
        m.put("tanggal", txtTglMaint.getText().trim());
        m.put("tindakan", txtTindakan.getText().trim());
        m.put("biaya", txtBiaya.getText().trim());
        m.put("teknisi", txtTeknisi.getText().trim());
        m.put("status", cmbStatusMaint.getSelectedItem().toString());
        try {
            ApiClient.ApiResponse res = ApiClient.post("/maintenance", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Log maintenance disimpan!"); txtIdMaint.setText(""); txtTindakan.setText(""); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void deleteRow(String prefix, String id) {
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!"); return; }
        if (JOptionPane.showConfirmDialog(this, "Yakin hapus " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete(prefix + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data dihapus!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
