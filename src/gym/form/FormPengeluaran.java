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
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormPengeluaran extends JInternalFrame {

    private final DefaultTableModel model;
    private final JTextField txtId = new JTextField();
    private final JTextField txtTanggal = new JTextField(LocalDate.now().toString());
    private final JComboBox<String> cmbKategori = new JComboBox<>(new String[]{"Utilitas", "Gaji & Komisi", "Maintenance", "Operasional", "Lainnya"});
    private final JTextField txtDeskripsi = new JTextField();
    private final JTextField txtJumlah = new JTextField();

    public FormPengeluaran() {
        setClosable(true); setIconifiable(true); setMaximizable(true); setResizable(true);
        setTitle("Pengeluaran Operasional");
        setSize(920, 530);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(192, 57, 43));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("Catat Pengeluaran Operasional Gym");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 420, 26);
        header.add(lblH);

        JPanel pIn = new JPanel(null);
        pIn.setBackground(Color.WHITE);
        pIn.setPreferredSize(new java.awt.Dimension(0, 175));

        addLbl(pIn, "ID Pengeluaran", 20, 16); txtId.setBounds(140, 14, 150, 28); pIn.add(txtId);
        addLbl(pIn, "Tanggal", 20, 50); txtTanggal.setBounds(140, 48, 150, 28); pIn.add(txtTanggal);
        addLbl(pIn, "Kategori", 20, 84); cmbKategori.setBounds(140, 82, 180, 28); pIn.add(cmbKategori);
        addLbl(pIn, "Deskripsi", 360, 16); txtDeskripsi.setBounds(460, 14, 380, 28); pIn.add(txtDeskripsi);
        addLbl(pIn, "Jumlah (Rp)", 360, 50); txtJumlah.setBounds(460, 48, 160, 28); pIn.add(txtJumlah);

        JButton bSimpan = makeBtn("Simpan", new Color(46, 204, 113), 360, 100);
        JButton bEdit = makeBtn("Edit", new Color(41, 128, 185), 475, 100);
        JButton bHapus = makeBtn("Hapus", new Color(192, 57, 43), 590, 100);
        JButton bReset = makeBtn("Reset", new Color(243, 156, 18), 705, 100);
        pIn.add(bSimpan); pIn.add(bEdit); pIn.add(bHapus); pIn.add(bReset);

        model = new DefaultTableModel(new String[]{"ID Pengeluaran", "Tanggal", "Kategori", "Deskripsi", "Jumlah (Rp)"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(model);
        SwingUtil.styleReportTable(tbl, new Color(192, 57, 43));
        tbl.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tbl.getSelectedRow();
                if (r < 0) return;
                txtId.setText(model.getValueAt(r, 0).toString());
                txtTanggal.setText(model.getValueAt(r, 1).toString());
                cmbKategori.setSelectedItem(model.getValueAt(r, 2).toString());
                txtDeskripsi.setText(model.getValueAt(r, 3).toString());
                txtJumlah.setText(model.getValueAt(r, 4).toString());
            }
        });

        bSimpan.addActionListener(e -> save(false));
        bEdit.addActionListener(e -> save(true));
        bHapus.addActionListener(e -> hapus());
        bReset.addActionListener(e -> { txtId.setText(""); txtDeskripsi.setText(""); txtJumlah.setText(""); });

        JPanel topWrap = new JPanel(new BorderLayout());
        topWrap.add(header, BorderLayout.NORTH);
        topWrap.add(pIn, BorderLayout.CENTER);
        add(topWrap, BorderLayout.NORTH);
        add(new JScrollPane(tbl), BorderLayout.CENTER);

        muatData();
    }

    private void addLbl(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(44, 62, 80));
        l.setBounds(x, y, 115, 25);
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

    private void muatData() {
        model.setRowCount(0);
        try {
            ApiClient.ApiResponse res = ApiClient.get("/pengeluaran");
            if (res.ok()) for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                model.addRow(new Object[]{r.get("id_pengeluaran"), r.get("tanggal"), r.get("kategori"), r.get("deskripsi"), r.get("jumlah")});
            }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void save(boolean isEdit) {
        String id = txtId.getText().trim();
        if (id.isEmpty() || txtDeskripsi.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "ID & Deskripsi wajib diisi!"); return; }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_pengeluaran", id);
        m.put("tanggal", txtTanggal.getText().trim());
        m.put("kategori", cmbKategori.getSelectedItem().toString());
        m.put("deskripsi", txtDeskripsi.getText().trim());
        m.put("jumlah", txtJumlah.getText().trim());
        try {
            ApiClient.ApiResponse res = isEdit
                ? ApiClient.put("/pengeluaran/" + ApiClient.encodePath(id), ApiClient.buildJson(m))
                : ApiClient.post("/pengeluaran", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Pengeluaran disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void hapus() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete("/pengeluaran/" + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data dihapus!"); muatData(); }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
