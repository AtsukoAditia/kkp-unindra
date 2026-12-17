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
import java.util.Locale;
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

public class FormProgresMember extends JInternalFrame {

    private final DefaultTableModel model;
    private final JTextField txtId = new JTextField();
    private final JComboBox<String> cmbMember = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField(LocalDate.now().toString());
    private final JTextField txtBerat = new JTextField();
    private final JTextField txtTinggi = new JTextField();
    private final JTextField txtBmi = new JTextField();
    private final JTextField txtLemak = new JTextField("0");
    private final JTextField txtCatatan = new JTextField();

    public FormProgresMember() {
        setClosable(true); setIconifiable(true); setMaximizable(true); setResizable(true);
        setTitle("Rekam Progres Tubuh Member");
        setSize(980, 560);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(22, 160, 133));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("Rekam Progres Tubuh & BMI Member");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 420, 26);
        header.add(lblH);
        add(header, BorderLayout.NORTH);

        JPanel pIn = new JPanel(null);
        pIn.setBackground(Color.WHITE);
        pIn.setPreferredSize(new java.awt.Dimension(0, 195));

        addLbl(pIn, "ID Progres", 20, 16); txtId.setBounds(130, 14, 150, 28); pIn.add(txtId);
        addLbl(pIn, "Member", 20, 50); cmbMember.setBounds(130, 48, 280, 28); pIn.add(cmbMember);
        addLbl(pIn, "Tanggal", 20, 84); txtTanggal.setBounds(130, 82, 150, 28); pIn.add(txtTanggal);
        addLbl(pIn, "Berat (kg)", 20, 118); txtBerat.setBounds(130, 116, 100, 28); pIn.add(txtBerat);
        addLbl(pIn, "Tinggi (cm)", 250, 118); txtTinggi.setBounds(340, 116, 100, 28); pIn.add(txtTinggi);
        addLbl(pIn, "BMI", 470, 16); txtBmi.setBounds(570, 14, 100, 28); txtBmi.setEditable(false); pIn.add(txtBmi);
        addLbl(pIn, "Lemak (%)", 470, 50); txtLemak.setBounds(570, 48, 100, 28); pIn.add(txtLemak);
        addLbl(pIn, "Catatan", 470, 84); txtCatatan.setBounds(570, 82, 320, 28); pIn.add(txtCatatan);

        JButton bHitung = makeBtn("Hitung BMI", new Color(52, 152, 219), 680, 14);
        JButton bSimpan = makeBtn("Simpan", new Color(46, 204, 113), 470, 128);
        JButton bHapus = makeBtn("Hapus", new Color(192, 57, 43), 585, 128);
        JButton bReset = makeBtn("Reset", new Color(243, 156, 18), 700, 128);
        pIn.add(bHitung); pIn.add(bSimpan); pIn.add(bHapus); pIn.add(bReset);

        model = new DefaultTableModel(new String[]{"ID Progres", "ID Member", "Nama Member", "Tanggal", "Berat (kg)", "Tinggi (cm)", "BMI", "Lemak (%)", "Catatan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(model);
        SwingUtil.styleReportTable(tbl, new Color(22, 160, 133));
        tbl.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tbl.getSelectedRow();
                if (r < 0) return;
                txtId.setText(model.getValueAt(r, 0).toString());
                txtTanggal.setText(model.getValueAt(r, 3).toString());
                txtBerat.setText(model.getValueAt(r, 4).toString());
                txtTinggi.setText(model.getValueAt(r, 5).toString());
                txtBmi.setText(model.getValueAt(r, 6).toString());
                txtLemak.setText(model.getValueAt(r, 7).toString());
                txtCatatan.setText(model.getValueAt(r, 8).toString());
            }
        });

        bHitung.addActionListener(e -> hitungBmi());
        bSimpan.addActionListener(e -> simpan());
        bHapus.addActionListener(e -> hapus());
        bReset.addActionListener(e -> { txtId.setText(""); txtBerat.setText(""); txtTinggi.setText(""); txtBmi.setText(""); txtLemak.setText("0"); txtCatatan.setText(""); });

        add(pIn, BorderLayout.NORTH);
        // Re-add header at top using wrapper
        remove(header);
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
        l.setBounds(x, y, 105, 25);
        p.add(l);
    }

    private JButton makeBtn(String t, Color bg, int x, int y) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBounds(x, y, 105, 30);
        SwingUtil.makeOpaque(b);
        return b;
    }

    private double hitungBmi() {
        try {
            double bb = Double.parseDouble(txtBerat.getText().trim());
            double tbM = Double.parseDouble(txtTinggi.getText().trim()) / 100.0;
            if (tbM <= 0) return 0;
            double bmi = bb / (tbM * tbM);
            txtBmi.setText(String.format(Locale.US, "%.2f", bmi));
            return bmi;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Masukkan angka Berat (kg) dan Tinggi (cm) yang valid!");
            return 0;
        }
    }

    private void muatData() {
        model.setRowCount(0);
        cmbMember.removeAllItems();
        try {
            Map<String, String> namaMember = new HashMap<>();
            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                    namaMember.put(r.get("id_member"), r.get("nama"));
                    cmbMember.addItem(r.get("id_member") + " - " + r.get("nama"));
                }
            }
            ApiClient.ApiResponse res = ApiClient.get("/progres");
            if (res.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                    String idM = r.get("id_member");
                    model.addRow(new Object[]{r.get("id_progres"), idM, namaMember.getOrDefault(idM, idM),
                        r.get("tanggal"), r.get("berat_badan"), r.get("tinggi_badan"), r.get("bmi"), r.get("lemak_tubuh"), r.getOrDefault("catatan", "")});
                }
            }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void simpan() {
        String id = txtId.getText().trim();
        Object sel = cmbMember.getSelectedItem();
        if (id.isEmpty() || sel == null) { JOptionPane.showMessageDialog(this, "ID Progres dan Member wajib diisi!"); return; }
        if (txtBmi.getText().trim().isEmpty()) hitungBmi();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_progres", id);
        m.put("id_member", sel.toString().split(" - ")[0].trim());
        m.put("tanggal", txtTanggal.getText().trim());
        m.put("berat_badan", txtBerat.getText().trim());
        m.put("tinggi_badan", txtTinggi.getText().trim());
        m.put("bmi", txtBmi.getText().trim());
        m.put("lemak_tubuh", txtLemak.getText().trim());
        m.put("catatan", txtCatatan.getText().trim());
        try {
            ApiClient.ApiResponse res = ApiClient.post("/progres", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Progres member disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void hapus() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete("/progres/" + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data dihapus!"); muatData(); }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
