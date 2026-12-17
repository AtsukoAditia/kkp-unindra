package gym.komponen;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Panel filter tanggal untuk laporan: preset cepat (Hari Ini, 7 Hari, 1 Bulan, Tahun Ini, Semua) + rentang custom.
 */
public class PanelFilterTanggal extends JPanel {

    private final JComboBox<String> cmbPreset = new JComboBox<>(new String[]{
        "Semua", "Hari Ini", "7 Hari Terakhir", "1 Bulan Terakhir", "Tahun Ini", "Custom"
    });
    private final JTextField txtDari = new JTextField(9);
    private final JTextField txtSampai = new JTextField(9);
    private final JButton btnFilter = new JButton("Terapkan");
    private final JButton btnExport = new JButton("Export Excel");

    public PanelFilterTanggal(Runnable onFilter, Runnable onExport) {
        setLayout(new FlowLayout(FlowLayout.CENTER, 8, 6));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(225, 228, 232)));

        JLabel l1 = new JLabel("Periode:");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(l1);

        cmbPreset.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        add(cmbPreset);

        JLabel l2 = new JLabel("Dari:");
        l2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(l2);
        txtDari.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        add(txtDari);

        JLabel l3 = new JLabel("Sampai:");
        l3.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(l3);
        txtSampai.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        add(txtSampai);

        btnFilter.setBackground(new Color(52, 152, 219));
        btnFilter.setForeground(Color.WHITE);
        btnFilter.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(btnFilter);

        btnExport.setBackground(new Color(39, 174, 96));
        btnExport.setForeground(Color.WHITE);
        btnExport.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(btnExport);

        SwingUtil.makeOpaque(btnFilter, btnExport);

        applyPreset();
        cmbPreset.addActionListener(e -> {
            applyPreset();
            if (!"Custom".equals(cmbPreset.getSelectedItem()) && onFilter != null) {
                onFilter.run();
            }
        });
        btnFilter.addActionListener(e -> {
            if (onFilter != null) onFilter.run();
        });
        btnExport.addActionListener(e -> {
            if (onExport != null) onExport.run();
        });
    }

    private void applyPreset() {
        String p = String.valueOf(cmbPreset.getSelectedItem());
        LocalDate now = LocalDate.now();
        switch (p) {
            case "Semua":
                txtDari.setText("");
                txtSampai.setText("");
                break;
            case "Hari Ini":
                txtDari.setText(now.toString());
                txtSampai.setText(now.toString());
                break;
            case "7 Hari Terakhir":
                txtDari.setText(now.minusDays(7).toString());
                txtSampai.setText(now.toString());
                break;
            case "1 Bulan Terakhir":
                txtDari.setText(now.minusMonths(1).toString());
                txtSampai.setText(now.toString());
                break;
            case "Tahun Ini":
                txtDari.setText(now.withDayOfYear(1).toString());
                txtSampai.setText(now.toString());
                break;
        }
    }

    public boolean inRange(String tgl) {
        String dari = txtDari.getText().trim();
        String sampai = txtSampai.getText().trim();
        if (dari.isEmpty() && sampai.isEmpty()) return true;
        if (tgl == null || tgl.isEmpty()) return false;
        if (!dari.isEmpty() && tgl.compareTo(dari) < 0) return false;
        if (!sampai.isEmpty() && tgl.compareTo(sampai) > 0) return false;
        return true;
    }
}
