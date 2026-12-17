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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormSesiPT extends JInternalFrame {

    private final DefaultTableModel model;
    private final JTextField txtId = new JTextField();
    private final JComboBox<String> cmbMember = new JComboBox<>();
    private final JComboBox<String> cmbTrainer = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField(LocalDate.now().toString());
    private final JTextField txtJam = new JTextField("18:00 - 19:00");
    private final JTextField txtJumlah = new JTextField("4");
    private final JTextField txtSisa = new JTextField("4");
    private final JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"Aktif", "Selesai", "Batal"});
    private final JTextField txtCatatan = new JTextField();

    public FormSesiPT() {
        setClosable(true); setIconifiable(true); setMaximizable(true); setResizable(true);
        setTitle("Manajemen Sesi Privat Personal Trainer");
        setSize(1020, 570);
        setLayout(new BorderLayout());

        PanelGradient header = new PanelGradient();
        header.setColorStart(new Color(243, 156, 18));
        header.setPreferredSize(new java.awt.Dimension(0, 42));
        header.setLayout(null);
        JLabel lblH = new JLabel("Manajemen Sesi Privat Personal Trainer (1-on-1)");
        lblH.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblH.setForeground(Color.WHITE);
        lblH.setBounds(15, 8, 450, 26);
        header.add(lblH);

        JPanel pIn = new JPanel(null);
        pIn.setBackground(Color.WHITE);
        pIn.setPreferredSize(new java.awt.Dimension(0, 200));

        addLbl(pIn, "ID Sesi", 20, 14); txtId.setBounds(130, 12, 150, 28); pIn.add(txtId);
        addLbl(pIn, "Member", 20, 48); cmbMember.setBounds(130, 46, 270, 28); pIn.add(cmbMember);
        addLbl(pIn, "Trainer", 20, 82); cmbTrainer.setBounds(130, 80, 270, 28); pIn.add(cmbTrainer);
        addLbl(pIn, "Tanggal", 20, 116); txtTanggal.setBounds(130, 114, 130, 28); pIn.add(txtTanggal);
        addLbl(pIn, "Jam", 275, 116); txtJam.setBounds(315, 114, 120, 28); pIn.add(txtJam);

        addLbl(pIn, "Jml Sesi", 460, 14); txtJumlah.setBounds(550, 12, 80, 28); pIn.add(txtJumlah);
        addLbl(pIn, "Sisa Sesi", 650, 14); txtSisa.setBounds(730, 12, 80, 28); pIn.add(txtSisa);
        addLbl(pIn, "Status", 460, 48); cmbStatus.setBounds(550, 46, 150, 28); pIn.add(cmbStatus);
        addLbl(pIn, "Catatan", 460, 82); txtCatatan.setBounds(550, 80, 320, 28); pIn.add(txtCatatan);

        JButton bSimpan = makeBtn("Simpan", new Color(46, 204, 113), 460, 125);
        JButton bPakai = makeBtn("Pakai 1 Sesi", new Color(41, 128, 185), 575, 125);
        JButton bHapus = makeBtn("Hapus", new Color(192, 57, 43), 690, 125);
        pIn.add(bSimpan); pIn.add(bPakai); pIn.add(bHapus);

        model = new DefaultTableModel(new String[]{"ID Sesi", "ID Member", "Member", "ID Trainer", "Trainer", "Tanggal", "Jam", "Total", "Sisa", "Status", "Catatan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(model);
        SwingUtil.styleReportTable(tbl, new Color(243, 156, 18));
        tbl.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int r = tbl.getSelectedRow();
                if (r < 0) return;
                txtId.setText(model.getValueAt(r, 0).toString());
                pilihById(cmbMember, model.getValueAt(r, 1).toString());
                pilihById(cmbTrainer, model.getValueAt(r, 3).toString());
                txtTanggal.setText(model.getValueAt(r, 5).toString());
                txtJam.setText(model.getValueAt(r, 6).toString());
                txtJumlah.setText(model.getValueAt(r, 7).toString());
                txtSisa.setText(model.getValueAt(r, 8).toString());
                cmbStatus.setSelectedItem(model.getValueAt(r, 9).toString());
                txtCatatan.setText(model.getValueAt(r, 10).toString());
            }
        });

        bSimpan.addActionListener(e -> simpan(false));
        bPakai.addActionListener(e -> pakaiSatuSesi());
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
        l.setBounds(x, y, 95, 25);
        p.add(l);
    }

    private JButton makeBtn(String t, Color bg, int x, int y) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBounds(x, y, 110, 32);
        SwingUtil.makeOpaque(b);
        return b;
    }

    private void pilihById(JComboBox<String> c, String id) {
        for (int i = 0; i < c.getItemCount(); i++) {
            if (c.getItemAt(i).startsWith(id + " - ")) { c.setSelectedIndex(i); return; }
        }
    }

    private void muatData() {
        model.setRowCount(0);
        cmbMember.removeAllItems();
        cmbTrainer.removeAllItems();
        try {
            Map<String, String> nmMember = new HashMap<>(), nmTrainer = new HashMap<>();
            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                nmMember.put(r.get("id_member"), r.get("nama"));
                cmbMember.addItem(r.get("id_member") + " - " + r.get("nama"));
            }
            ApiClient.ApiResponse tres = ApiClient.get("/trainer");
            if (tres.ok()) for (Map<String, String> r : ApiClient.parseDataArray(tres.body)) {
                nmTrainer.put(r.get("id_trainer"), r.get("nama"));
                cmbTrainer.addItem(r.get("id_trainer") + " - " + r.get("nama"));
            }
            ApiClient.ApiResponse res = ApiClient.get("/sesi_pt");
            if (res.ok()) for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                String idM = r.get("id_member"), idT = r.get("id_trainer");
                model.addRow(new Object[]{r.get("id_sesi"), idM, nmMember.getOrDefault(idM, idM),
                    idT, nmTrainer.getOrDefault(idT, idT), r.get("tanggal"), r.get("jam"),
                    r.get("jumlah_sesi"), r.get("sisa_sesi"), r.get("status"), r.getOrDefault("catatan", "")});
            }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void simpan(boolean isEdit) {
        String id = txtId.getText().trim();
        if (id.isEmpty() || cmbMember.getSelectedItem() == null || cmbTrainer.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "ID Sesi, Member, dan Trainer wajib diisi!"); return;
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_sesi", id);
        m.put("id_member", cmbMember.getSelectedItem().toString().split(" - ")[0].trim());
        m.put("id_trainer", cmbTrainer.getSelectedItem().toString().split(" - ")[0].trim());
        m.put("tanggal", txtTanggal.getText().trim());
        m.put("jam", txtJam.getText().trim());
        m.put("jumlah_sesi", txtJumlah.getText().trim());
        m.put("sisa_sesi", txtSisa.getText().trim());
        m.put("status", cmbStatus.getSelectedItem().toString());
        m.put("catatan", txtCatatan.getText().trim());
        try {
            ApiClient.ApiResponse res = isEdit
                ? ApiClient.put("/sesi_pt/" + ApiClient.encodePath(id), ApiClient.buildJson(m))
                : ApiClient.post("/sesi_pt", ApiClient.buildJson(m));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Sesi PT disimpan!"); muatData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void pakaiSatuSesi() {
        if (txtId.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Pilih data sesi dari tabel!"); return; }
        int sisa = 0;
        try { sisa = Integer.parseInt(txtSisa.getText().trim()); } catch (Exception ignored) {}
        if (sisa <= 0) { JOptionPane.showMessageDialog(this, "Sisa sesi sudah 0!"); return; }
        sisa--;
        txtSisa.setText(String.valueOf(sisa));
        if (sisa == 0) cmbStatus.setSelectedItem("Selesai");
        simpan(true);
    }

    private void hapus() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) return;
        try {
            ApiClient.ApiResponse res = ApiClient.delete("/sesi_pt/" + ApiClient.encodePath(id));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data dihapus!"); muatData(); }
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
