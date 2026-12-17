package gym.form;

import gym.koneksi.ApiClient;
import gym.komponen.PanelGradient;
import gym.komponen.SwingUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

public class FormManajemenUser extends JInternalFrame {

    private final DefaultTableModel model;
    private final JTextField txtId = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtUsername = new JTextField();
    private final JTextField txtPassword = new JTextField();
    private final JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Admin", "Kasir", "Resepsionis"});

    public FormManajemenUser() {
        setClosable(true); setIconifiable(true); setMaximizable(true); setResizable(true);
        setTitle("Manajemen User & Hak Akses");
        setSize(880, 510);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(44, 62, 80));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("Manajemen User & Hak Akses (Role)");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 420, 26);
        header.add(lblH);

        JPanel pIn = new JPanel(null);
        pIn.setBackground(Color.WHITE);
        pIn.setPreferredSize(new java.awt.Dimension(0, 170));

        addLbl(pIn, "ID Admin", 20, 16); txtId.setBounds(125, 14, 150, 28); pIn.add(txtId);
        addLbl(pIn, "Nama Lengkap", 20, 50); txtNama.setBounds(125, 48, 250, 28); pIn.add(txtNama);
        addLbl(pIn, "Role", 20, 84); cmbRole.setBounds(125, 82, 160, 28); pIn.add(cmbRole);
        addLbl(pIn, "Username", 420, 16); txtUsername.setBounds(515, 14, 200, 28); pIn.add(txtUsername);
        addLbl(pIn, "Password", 420, 50); txtPassword.setBounds(515, 48, 200, 28); pIn.add(txtPassword);

        JButton bSimpan = makeBtn("Simpan", new Color(46, 204, 113), 420, 95);
        JButton bEdit = makeBtn("Edit", new Color(41, 128, 185), 535, 95);
        JButton bHapus = makeBtn("Hapus", new Color(192, 57, 43), 650, 95);
        pIn.add(bSimpan); pIn.add(bEdit); pIn.add(bHapus);

        model = new DefaultTableModel(new String[]{"ID Admin", "Nama", "Username", "Password", "Role"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(model);
        SwingUtil.styleReportTable(tbl, new Color(44, 62, 80));
        tbl.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tbl.getSelectedRow();
                if (r < 0) return;
                txtId.setText(model.getValueAt(r, 0).toString());
                txtNama.setText(model.getValueAt(r, 1).toString());
                txtUsername.setText(model.getValueAt(r, 2).toString());
                txtPassword.setText(model.getValueAt(r, 3).toString());
                cmbRole.setSelectedItem(model.getValueAt(r, 4).toString());
            }
        });

        bSimpan.addActionListener(e -> save(false));
        bEdit.addActionListener(e -> save(true));
        bHapus.addActionListener(e -> hapus());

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
        l.setBounds(x, y, 100, 25);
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
            ApiClient.ApiResponse res = ApiClient.get("/admin");
            if (res.ok()) for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                model.addRow(new Object[]{r.get("id_admin"), r.get("nama"), r.get("username"), r.get("password"), r.getOrDefault("role", "Admin")});
            }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void save(boolean isEdit) {
        String id = txtId.getText().trim();
        if (id.isEmpty() || txtUsername.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "ID & Username wajib diisi!"); return; }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_admin", id);
        m.put("nama", txtNama.getText().trim());
        m.put("username", txtUsername.getText().trim());
        m.put("password", txtPassword.getText().trim());
        m.put("role", cmbRole.getSelectedItem().toString());
        try {
            ApiClient.ApiResponse res = isEdit
                ? ApiClient.put("/admin/" + ApiClient.encodePath(id), ApiClient.buildJson(m))
                : ApiClient.post("/admin", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "User disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void hapus() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete("/admin/" + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "User dihapus!"); muatData(); }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
