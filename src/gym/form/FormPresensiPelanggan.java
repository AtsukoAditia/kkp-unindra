package gym.form;

import gym.koneksi.ApiClient;
import gym.komponen.SwingUtil;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormPresensiPelanggan extends javax.swing.JInternalFrame {

    private DefaultTableModel model;

    public FormPresensiPelanggan() {
        initComponents();
        panelHeader.setColorStart(new Color(142, 68, 173));
        setupTabel();
        tampilData();
        txtTanggal.setText(LocalDate.now().toString());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new gym.komponen.PanelGradient();
        lblHeader = new javax.swing.JLabel();
        panelInput = new javax.swing.JPanel();
        lblIdPresensi = new javax.swing.JLabel();
        txtIdPresensi = new javax.swing.JTextField();
        lblMember = new javax.swing.JLabel();
        cmbMember = new javax.swing.JComboBox<>();
        lblKelas = new javax.swing.JLabel();
        cmbKelas = new javax.swing.JComboBox<>();
        lblTanggal = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        lblFmtTgl = new javax.swing.JLabel();
        lblJamCheckin = new javax.swing.JLabel();
        txtJamCheckin = new javax.swing.JTextField();
        lblJamCheckout = new javax.swing.JLabel();
        txtJamCheckout = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblKeterangan = new javax.swing.JLabel();
        txtKeterangan = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tabelPresensi = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Presensi Pelanggan");
        getContentPane().setLayout(null);

        panelHeader.setLayout(null);

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("Transaksi Presensi Pelanggan (Member)");
        panelHeader.add(lblHeader);
        lblHeader.setBounds(15, 8, 420, 25);

        getContentPane().add(panelHeader);
        panelHeader.setBounds(0, 0, 1020, 40);

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setLayout(null);

        lblIdPresensi.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblIdPresensi.setForeground(new java.awt.Color(44, 62, 80));
        lblIdPresensi.setText("ID Presensi");
        panelInput.add(lblIdPresensi);
        lblIdPresensi.setBounds(20, 20, 120, 25);

        txtIdPresensi.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtIdPresensi);
        txtIdPresensi.setBounds(145, 18, 180, 30);

        lblMember.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMember.setForeground(new java.awt.Color(44, 62, 80));
        lblMember.setText("Pelanggan (Member)");
        panelInput.add(lblMember);
        lblMember.setBounds(20, 55, 125, 25);

        cmbMember.setEditable(true);
        cmbMember.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(cmbMember);
        cmbMember.setBounds(145, 52, 225, 30);

        btnCekMember = new javax.swing.JButton("Cek");
        btnCekMember.setBackground(new java.awt.Color(52, 152, 219));
        btnCekMember.setFont(new java.awt.Font("Segoe UI", 1, 11));
        btnCekMember.setForeground(new java.awt.Color(255, 255, 255));
        btnCekMember.addActionListener(evt -> cekStatusMembership());
        panelInput.add(btnCekMember);
        btnCekMember.setBounds(375, 52, 70, 30);
        SwingUtil.makeOpaque(btnCekMember);

        lblKelas.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblKelas.setForeground(new java.awt.Color(44, 62, 80));
        lblKelas.setText("Kelas (Opsional)");
        panelInput.add(lblKelas);
        lblKelas.setBounds(20, 90, 120, 25);

        cmbKelas.setEditable(true);
        cmbKelas.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(cmbKelas);
        cmbKelas.setBounds(145, 87, 300, 30);

        lblTanggal.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTanggal.setForeground(new java.awt.Color(44, 62, 80));
        lblTanggal.setText("Tanggal");
        panelInput.add(lblTanggal);
        lblTanggal.setBounds(20, 125, 120, 25);

        txtTanggal.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtTanggal);
        txtTanggal.setBounds(145, 122, 150, 30);

        lblFmtTgl.setFont(new java.awt.Font("Segoe UI", 2, 11));
        lblFmtTgl.setForeground(new java.awt.Color(149, 165, 166));
        lblFmtTgl.setText("(yyyy-MM-dd)");
        panelInput.add(lblFmtTgl);
        lblFmtTgl.setBounds(300, 125, 100, 25);

        lblJamCheckin.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblJamCheckin.setForeground(new java.awt.Color(44, 62, 80));
        lblJamCheckin.setText("Jam Check-in");
        panelInput.add(lblJamCheckin);
        lblJamCheckin.setBounds(20, 160, 120, 25);

        txtJamCheckin.setFont(new java.awt.Font("Segoe UI", 0, 13));
        txtJamCheckin.setText("08:00");
        panelInput.add(txtJamCheckin);
        txtJamCheckin.setBounds(145, 157, 100, 30);

        lblJamCheckout.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblJamCheckout.setForeground(new java.awt.Color(44, 62, 80));
        lblJamCheckout.setText("Jam Check-out");
        panelInput.add(lblJamCheckout);
        lblJamCheckout.setBounds(255, 160, 95, 25);

        txtJamCheckout.setFont(new java.awt.Font("Segoe UI", 0, 13));
        txtJamCheckout.setText("09:30");
        panelInput.add(txtJamCheckout);
        txtJamCheckout.setBounds(350, 157, 95, 30);

        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblStatus.setForeground(new java.awt.Color(44, 62, 80));
        lblStatus.setText("Status Kehadiran");
        panelInput.add(lblStatus);
        lblStatus.setBounds(500, 20, 120, 25);

        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 13));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hadir", "Izin", "Tidak Hadir" }));
        panelInput.add(cmbStatus);
        cmbStatus.setBounds(620, 18, 150, 30);

        lblKeterangan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblKeterangan.setForeground(new java.awt.Color(44, 62, 80));
        lblKeterangan.setText("Keterangan");
        panelInput.add(lblKeterangan);
        lblKeterangan.setBounds(500, 55, 120, 25);

        txtKeterangan.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtKeterangan);
        txtKeterangan.setBounds(620, 52, 300, 30);

        btnSimpan.setBackground(new java.awt.Color(46, 204, 113));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.setBorderPainted(false);
        btnSimpan.setFocusPainted(false);
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnSimpanActionPerformed(evt); }
        });
        panelInput.add(btnSimpan);
        btnSimpan.setBounds(500, 100, 110, 33);

        btnEdit.setBackground(new java.awt.Color(41, 128, 185));
        btnEdit.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnEdit.setForeground(new java.awt.Color(255, 255, 255));
        btnEdit.setText("Edit");
        btnEdit.setBorderPainted(false);
        btnEdit.setFocusPainted(false);
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnEditActionPerformed(evt); }
        });
        panelInput.add(btnEdit);
        btnEdit.setBounds(615, 100, 110, 33);

        btnHapus.setBackground(new java.awt.Color(192, 57, 43));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.setBorderPainted(false);
        btnHapus.setFocusPainted(false);
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnHapusActionPerformed(evt); }
        });
        panelInput.add(btnHapus);
        btnHapus.setBounds(500, 138, 110, 33);

        btnReset.setBackground(new java.awt.Color(243, 156, 18));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Reset");
        btnReset.setBorderPainted(false);
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnResetActionPerformed(evt); }
        });
        panelInput.add(btnReset);
        btnReset.setBounds(615, 138, 110, 33);

        getContentPane().add(panelInput);
        panelInput.setBounds(0, 40, 1020, 205);

        tabelPresensi.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabelPresensi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID Presensi", "ID Member", "Nama Member", "Kelas", "Tanggal", "Check-in", "Check-out", "Status", "Keterangan"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabelPresensi);

        getContentPane().add(scrollPane);
        scrollPane.setBounds(10, 250, 1000, 285);

        setSize(new java.awt.Dimension(1020, 580));
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpan();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        edit();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapus();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        reset();
    }//GEN-LAST:event_btnResetActionPerformed

    private void setupTabel() {
        model = (DefaultTableModel) tabelPresensi.getModel();
        SwingUtil.styleReportTable(tabelPresensi, new Color(142, 68, 173));
        tabelPresensi.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tabelPresensi.getSelectedRow();
                if (r < 0) return;
                String idP = model.getValueAt(r, 0).toString();
                txtIdPresensi.setText(idP);
                pilihComboById(cmbMember, model.getValueAt(r, 1).toString());
                ambilDetailKelas(idP);
                txtTanggal.setText(model.getValueAt(r, 4).toString());
                txtJamCheckin.setText(model.getValueAt(r, 5).toString());
                txtJamCheckout.setText(model.getValueAt(r, 6).toString());
                cmbStatus.setSelectedItem(model.getValueAt(r, 7).toString());
                txtKeterangan.setText(model.getValueAt(r, 8).toString());
            }
        });
        SwingUtil.makeOpaque(btnSimpan, btnEdit, btnHapus, btnReset);
    }

    private void ambilDetailKelas(String idPresensi) {
        try {
            ApiClient.ApiResponse res = ApiClient.get("/presensi_pelanggan/" + ApiClient.encodePath(idPresensi));
            if (res.ok()) {
                Map<String, String> obj = ApiClient.parseObject(res.body);
                String idK = obj.getOrDefault("id_kelas", "");
                if (idK.isEmpty()) cmbKelas.setSelectedIndex(0);
                else pilihComboById(cmbKelas, idK);
            }
        } catch (Exception e) { /* ignore */ }
    }

    private void pilihComboById(javax.swing.JComboBox<String> cmb, String id) {
        for (int i = 0; i < cmb.getItemCount(); i++) {
            if (cmb.getItemAt(i).startsWith(id + " - ")) {
                cmb.setSelectedIndex(i);
                return;
            }
        }
        cmb.setSelectedItem(id);
    }

    private String extractId(javax.swing.JComboBox<String> cmb, boolean allowEmpty) {
        Object sel = cmb.getSelectedItem();
        if (sel == null) return "";
        String s = sel.toString().trim();
        if (allowEmpty && (s.isEmpty() || s.startsWith("- "))) return "";
        int idx = s.indexOf(" - ");
        return idx > 0 ? s.substring(0, idx).trim() : s;
    }

    private void tampilData() {
        model.setRowCount(0);
        cmbMember.removeAllItems();
        cmbKelas.removeAllItems();
        cmbKelas.addItem("- (Latihan Mandiri)");
        try {
            Map<String, String> namaMember = new HashMap<>();
            Map<String, String> namaKelas = new HashMap<>();
            ApiClient.ApiResponse mres = ApiClient.get("/member");
            if (mres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(mres.body)) {
                    String idM = r.get("id_member");
                    String nama = r.get("nama");
                    namaMember.put(idM, nama);
                    cmbMember.addItem(idM + " - " + nama);
                }
            }
            ApiClient.ApiResponse kres = ApiClient.get("/kelas");
            if (kres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(kres.body)) {
                    String idK = r.get("id_kelas");
                    String nama = r.get("nama_kelas");
                    namaKelas.put(idK, nama);
                    cmbKelas.addItem(idK + " - " + nama);
                }
            }

            ApiClient.ApiResponse res = ApiClient.get("/presensi_pelanggan");
            if (!res.ok()) {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
                return;
            }
            for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                String idM = r.get("id_member");
                String idK = r.getOrDefault("id_kelas", "");
                String kelasLabel = idK.isEmpty() ? "Latihan Mandiri" : namaKelas.getOrDefault(idK, idK);
                model.addRow(new Object[]{
                    r.get("id_presensi"), idM, namaMember.getOrDefault(idM, idM),
                    kelasLabel, r.get("tanggal"), r.get("jam_checkin"), r.get("jam_checkout"),
                    r.get("status_kehadiran"), r.getOrDefault("keterangan", "")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private Map<String, Object> formToMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id_presensi", txtIdPresensi.getText().trim());
        m.put("id_member", extractId(cmbMember, false));
        String idK = extractId(cmbKelas, true);
        m.put("id_kelas", idK.isEmpty() ? null : idK);
        m.put("tanggal", txtTanggal.getText().trim());
        m.put("jam_checkin", txtJamCheckin.getText().trim());
        m.put("jam_checkout", txtJamCheckout.getText().trim());
        m.put("status_kehadiran", cmbStatus.getSelectedItem().toString());
        m.put("keterangan", txtKeterangan.getText().trim());
        return m;
    }

    private void simpan() {
        if (txtIdPresensi.getText().trim().isEmpty() || extractId(cmbMember, false).isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Presensi dan Member harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            ApiClient.ApiResponse res = ApiClient.post("/presensi_pelanggan", ApiClient.buildJson(formToMap()));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data berhasil disimpan!"); reset(); tampilData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void edit() {
        if (txtIdPresensi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            String id = ApiClient.encodePath(txtIdPresensi.getText().trim());
            ApiClient.ApiResponse res = ApiClient.put("/presensi_pelanggan/" + id, ApiClient.buildJson(formToMap()));
            if (res.ok()) { JOptionPane.showMessageDialog(this, "Data berhasil diupdate!"); reset(); tampilData(); }
            else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void hapus() {
        if (txtIdPresensi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int c = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            try {
                String id = ApiClient.encodePath(txtIdPresensi.getText().trim());
                ApiClient.ApiResponse res = ApiClient.delete("/presensi_pelanggan/" + id);
                if (res.ok()) { JOptionPane.showMessageDialog(this, "Data berhasil dihapus!"); reset(); tampilData(); }
                else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
            } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
        }
    }

    private void reset() {
        txtIdPresensi.setText("");
        if (cmbMember.getItemCount() > 0) cmbMember.setSelectedIndex(0);
        if (cmbKelas.getItemCount() > 0) cmbKelas.setSelectedIndex(0);
        txtTanggal.setText(LocalDate.now().toString());
        txtJamCheckin.setText("08:00");
        txtJamCheckout.setText("09:30");
        cmbStatus.setSelectedIndex(0);
        txtKeterangan.setText("");
        txtIdPresensi.requestFocus();
    }

    private void cekStatusMembership() {
        String idM = extractId(cmbMember, false);
        if (idM.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih member terlebih dahulu!");
            return;
        }
        try {
            ApiClient.ApiResponse res = ApiClient.get("/pendaftaran");
            if (!res.ok()) return;
            String foundStatus = null;
            String expDate = "";
            for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                if (idM.equals(r.get("id_member"))) {
                    foundStatus = r.get("status");
                    expDate = r.getOrDefault("tanggal_expired", "");
                }
            }
            if (foundStatus == null) {
                JOptionPane.showMessageDialog(this, "Member " + idM + " belum memiliki pendaftaran membership.", "Cek Membership", JOptionPane.WARNING_MESSAGE);
            } else if ("Aktif".equalsIgnoreCase(foundStatus)) {
                JOptionPane.showMessageDialog(this, "Membership " + idM + ": AKTIF\nBerlaku hingga: " + expDate, "Check-in Diizinkan", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Membership " + idM + ": " + foundStatus.toUpperCase() + "\nTanggal Expired: " + expDate + "\nSilakan lakukan perpanjangan.", "Peringatan Membership", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private javax.swing.JButton btnCekMember;

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbKelas;
    private javax.swing.JComboBox<String> cmbMember;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblFmtTgl;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblIdPresensi;
    private javax.swing.JLabel lblJamCheckin;
    private javax.swing.JLabel lblJamCheckout;
    private javax.swing.JLabel lblKelas;
    private javax.swing.JLabel lblKeterangan;
    private javax.swing.JLabel lblMember;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggal;
    private gym.komponen.PanelGradient panelHeader;
    private javax.swing.JPanel panelInput;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelPresensi;
    private javax.swing.JTextField txtIdPresensi;
    private javax.swing.JTextField txtJamCheckin;
    private javax.swing.JTextField txtJamCheckout;
    private javax.swing.JTextField txtKeterangan;
    private javax.swing.JTextField txtTanggal;
    // End of variables declaration//GEN-END:variables
}
