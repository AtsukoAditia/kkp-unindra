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

public class FormPresensiKaryawan extends javax.swing.JInternalFrame {

    private DefaultTableModel model;

    public FormPresensiKaryawan() {
        initComponents();
        panelHeader.setColorStart(new Color(41, 128, 185));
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
        lblKaryawan = new javax.swing.JLabel();
        cmbKaryawan = new javax.swing.JComboBox<>();
        lblTanggal = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        lblFmtTgl = new javax.swing.JLabel();
        lblJamMasuk = new javax.swing.JLabel();
        txtJamMasuk = new javax.swing.JTextField();
        lblJamKeluar = new javax.swing.JLabel();
        txtJamKeluar = new javax.swing.JTextField();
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
        setTitle("Presensi Karyawan");
        getContentPane().setLayout(null);

        panelHeader.setLayout(null);

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("Transaksi Presensi Karyawan");
        panelHeader.add(lblHeader);
        lblHeader.setBounds(15, 8, 400, 25);

        getContentPane().add(panelHeader);
        panelHeader.setBounds(0, 0, 1000, 40);

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setLayout(null);

        lblIdPresensi.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblIdPresensi.setForeground(new java.awt.Color(44, 62, 80));
        lblIdPresensi.setText("ID Presensi");
        panelInput.add(lblIdPresensi);
        lblIdPresensi.setBounds(20, 22, 120, 25);

        txtIdPresensi.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtIdPresensi);
        txtIdPresensi.setBounds(145, 20, 180, 30);

        lblKaryawan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblKaryawan.setForeground(new java.awt.Color(44, 62, 80));
        lblKaryawan.setText("Karyawan");
        panelInput.add(lblKaryawan);
        lblKaryawan.setBounds(20, 58, 120, 25);

        cmbKaryawan.setEditable(true);
        cmbKaryawan.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(cmbKaryawan);
        cmbKaryawan.setBounds(145, 55, 300, 30);

        lblTanggal.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTanggal.setForeground(new java.awt.Color(44, 62, 80));
        lblTanggal.setText("Tanggal");
        panelInput.add(lblTanggal);
        lblTanggal.setBounds(20, 93, 120, 25);

        txtTanggal.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtTanggal);
        txtTanggal.setBounds(145, 90, 150, 30);

        lblFmtTgl.setFont(new java.awt.Font("Segoe UI", 2, 11));
        lblFmtTgl.setForeground(new java.awt.Color(149, 165, 166));
        lblFmtTgl.setText("(yyyy-MM-dd)");
        panelInput.add(lblFmtTgl);
        lblFmtTgl.setBounds(300, 93, 100, 25);

        lblJamMasuk.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblJamMasuk.setForeground(new java.awt.Color(44, 62, 80));
        lblJamMasuk.setText("Jam Masuk");
        panelInput.add(lblJamMasuk);
        lblJamMasuk.setBounds(20, 128, 120, 25);

        txtJamMasuk.setFont(new java.awt.Font("Segoe UI", 0, 13));
        txtJamMasuk.setText("08:00");
        panelInput.add(txtJamMasuk);
        txtJamMasuk.setBounds(145, 125, 100, 30);

        lblJamKeluar.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblJamKeluar.setForeground(new java.awt.Color(44, 62, 80));
        lblJamKeluar.setText("Jam Keluar");
        panelInput.add(lblJamKeluar);
        lblJamKeluar.setBounds(265, 128, 80, 25);

        txtJamKeluar.setFont(new java.awt.Font("Segoe UI", 0, 13));
        txtJamKeluar.setText("17:00");
        panelInput.add(txtJamKeluar);
        txtJamKeluar.setBounds(345, 125, 100, 30);

        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblStatus.setForeground(new java.awt.Color(44, 62, 80));
        lblStatus.setText("Status Kehadiran");
        panelInput.add(lblStatus);
        lblStatus.setBounds(20, 163, 120, 25);

        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 13));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hadir", "Izin", "Sakit", "Alpha" }));
        panelInput.add(cmbStatus);
        cmbStatus.setBounds(145, 160, 150, 30);

        lblKeterangan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblKeterangan.setForeground(new java.awt.Color(44, 62, 80));
        lblKeterangan.setText("Keterangan");
        panelInput.add(lblKeterangan);
        lblKeterangan.setBounds(20, 198, 120, 25);

        txtKeterangan.setFont(new java.awt.Font("Segoe UI", 0, 13));
        panelInput.add(txtKeterangan);
        txtKeterangan.setBounds(145, 195, 300, 30);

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
        btnSimpan.setBounds(520, 22, 110, 33);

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
        btnEdit.setBounds(635, 22, 110, 33);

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
        btnHapus.setBounds(520, 60, 110, 33);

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
        btnReset.setBounds(635, 60, 110, 33);

        getContentPane().add(panelInput);
        panelInput.setBounds(0, 40, 1000, 240);

        tabelPresensi.setFont(new java.awt.Font("Segoe UI", 0, 12));
        tabelPresensi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID Presensi", "ID Karyawan", "Nama Karyawan", "Jabatan", "Tanggal", "Jam Masuk", "Jam Keluar", "Status", "Keterangan"}
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        scrollPane.setViewportView(tabelPresensi);

        getContentPane().add(scrollPane);
        scrollPane.setBounds(10, 285, 980, 250);

        setSize(new java.awt.Dimension(1000, 580));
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
        SwingUtil.styleReportTable(tabelPresensi, new Color(41, 128, 185));
        tabelPresensi.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tabelPresensi.getSelectedRow();
                if (r < 0) return;
                txtIdPresensi.setText(model.getValueAt(r, 0).toString());
                String idK = model.getValueAt(r, 1).toString();
                pilihComboById(idK);
                txtTanggal.setText(model.getValueAt(r, 4).toString());
                txtJamMasuk.setText(model.getValueAt(r, 5).toString());
                txtJamKeluar.setText(model.getValueAt(r, 6).toString());
                cmbStatus.setSelectedItem(model.getValueAt(r, 7).toString());
                txtKeterangan.setText(model.getValueAt(r, 8).toString());
            }
        });
        SwingUtil.makeOpaque(btnSimpan, btnEdit, btnHapus, btnReset);
    }

    private void pilihComboById(String id) {
        for (int i = 0; i < cmbKaryawan.getItemCount(); i++) {
            if (cmbKaryawan.getItemAt(i).startsWith(id + " - ")) {
                cmbKaryawan.setSelectedIndex(i);
                return;
            }
        }
        cmbKaryawan.setSelectedItem(id);
    }

    private String getSelectedKaryawanId() {
        Object sel = cmbKaryawan.getSelectedItem();
        if (sel == null) return "";
        String s = sel.toString().trim();
        int idx = s.indexOf(" - ");
        return idx > 0 ? s.substring(0, idx).trim() : s;
    }

    private void tampilData() {
        model.setRowCount(0);
        cmbKaryawan.removeAllItems();
        try {
            Map<String, String> namaMap = new HashMap<>();
            Map<String, String> jabatanMap = new HashMap<>();
            ApiClient.ApiResponse kres = ApiClient.get("/karyawan");
            if (kres.ok()) {
                for (Map<String, String> r : ApiClient.parseDataArray(kres.body)) {
                    String idK = r.get("id_karyawan");
                    String nama = r.get("nama");
                    namaMap.put(idK, nama);
                    jabatanMap.put(idK, r.getOrDefault("jabatan", ""));
                    cmbKaryawan.addItem(idK + " - " + nama);
                }
            }

            ApiClient.ApiResponse res = ApiClient.get("/presensi_karyawan");
            if (!res.ok()) {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ApiClient.errorMessage(res.body));
                return;
            }
            for (Map<String, String> r : ApiClient.parseDataArray(res.body)) {
                String idK = r.get("id_karyawan");
                model.addRow(new Object[]{
                    r.get("id_presensi"), idK, namaMap.getOrDefault(idK, idK),
                    jabatanMap.getOrDefault(idK, "-"),
                    r.get("tanggal"), r.get("jam_masuk"), r.get("jam_keluar"),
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
        m.put("id_karyawan", getSelectedKaryawanId());
        m.put("tanggal", txtTanggal.getText().trim());
        m.put("jam_masuk", txtJamMasuk.getText().trim());
        m.put("jam_keluar", txtJamKeluar.getText().trim());
        m.put("status_kehadiran", cmbStatus.getSelectedItem().toString());
        m.put("keterangan", txtKeterangan.getText().trim());
        return m;
    }

    private void simpan() {
        if (txtIdPresensi.getText().trim().isEmpty() || getSelectedKaryawanId().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Presensi dan Karyawan harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            ApiClient.ApiResponse res = ApiClient.post("/presensi_karyawan", ApiClient.buildJson(formToMap()));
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
            ApiClient.ApiResponse res = ApiClient.put("/presensi_karyawan/" + id, ApiClient.buildJson(formToMap()));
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
                ApiClient.ApiResponse res = ApiClient.delete("/presensi_karyawan/" + id);
                if (res.ok()) { JOptionPane.showMessageDialog(this, "Data berhasil dihapus!"); reset(); tampilData(); }
                else JOptionPane.showMessageDialog(this, "Gagal: " + ApiClient.errorMessage(res.body));
            } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
        }
    }

    private void reset() {
        txtIdPresensi.setText("");
        if (cmbKaryawan.getItemCount() > 0) cmbKaryawan.setSelectedIndex(0);
        txtTanggal.setText(LocalDate.now().toString());
        txtJamMasuk.setText("08:00");
        txtJamKeluar.setText("17:00");
        cmbStatus.setSelectedIndex(0);
        txtKeterangan.setText("");
        txtIdPresensi.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbKaryawan;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblFmtTgl;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblIdPresensi;
    private javax.swing.JLabel lblJamKeluar;
    private javax.swing.JLabel lblJamMasuk;
    private javax.swing.JLabel lblKaryawan;
    private javax.swing.JLabel lblKeterangan;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggal;
    private gym.komponen.PanelGradient panelHeader;
    private javax.swing.JPanel panelInput;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelPresensi;
    private javax.swing.JTextField txtIdPresensi;
    private javax.swing.JTextField txtJamKeluar;
    private javax.swing.JTextField txtJamMasuk;
    private javax.swing.JTextField txtKeterangan;
    private javax.swing.JTextField txtTanggal;
    // End of variables declaration//GEN-END:variables
}
