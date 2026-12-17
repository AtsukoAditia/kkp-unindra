package gym.komponen;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;

/**
 * Panel pagination reusable untuk JTable dengan pilihan jumlah data per halaman.
 */
public class PanelPagination extends JPanel {

    private final JTable table;
    private final DefaultTableModel model;
    private final List<Object[]> allRows = new ArrayList<>();

    private final JComboBox<String> cmbPageSize = new JComboBox<>(new String[]{"10", "20", "50", "100", "Semua"});
    private final JButton btnFirst = new JButton("<<");
    private final JButton btnPrev = new JButton("< Prev");
    private final JLabel lblInfo = new JLabel("Hal 1 / 1 (0 data)");
    private final JButton btnNext = new JButton("Next >");
    private final JButton btnLast = new JButton(">>");

    private int currentPage = 1;
    private boolean isPaging = false;
    private final Timer debounceTimer;

    public PanelPagination(JTable table) {
        this.table = table;
        this.model = (DefaultTableModel) table.getModel();

        setLayout(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        setBackground(new Color(248, 249, 250));
        setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(225, 228, 232)));

        JLabel lblPerPage = new JLabel("Tampilkan:");
        lblPerPage.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblPerPage.setForeground(new Color(44, 62, 80));

        cmbPageSize.setSelectedItem("20");
        cmbPageSize.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        styleNavBtn(btnFirst);
        styleNavBtn(btnPrev);
        styleNavBtn(btnNext);
        styleNavBtn(btnLast);

        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblInfo.setForeground(new Color(44, 62, 80));

        add(lblPerPage);
        add(cmbPageSize);
        add(btnFirst);
        add(btnPrev);
        add(lblInfo);
        add(btnNext);
        add(btnLast);

        debounceTimer = new Timer(60, e -> snapshotAndRender());
        debounceTimer.setRepeats(false);

        model.addTableModelListener(e -> {
            if (isPaging) return;
            if (e.getType() == TableModelEvent.INSERT || e.getType() == TableModelEvent.DELETE) {
                debounceTimer.restart();
            }
        });

        cmbPageSize.addActionListener(e -> {
            currentPage = 1;
            renderPage();
        });
        btnFirst.addActionListener(e -> { currentPage = 1; renderPage(); });
        btnPrev.addActionListener(e -> { if (currentPage > 1) { currentPage--; renderPage(); } });
        btnNext.addActionListener(e -> {
            if (currentPage < getTotalPages()) { currentPage++; renderPage(); }
        });
        btnLast.addActionListener(e -> { currentPage = getTotalPages(); renderPage(); });

        if (model.getRowCount() > 0) {
            snapshotAndRender();
        }
    }

    private void styleNavBtn(JButton b) {
        b.setBackground(new Color(44, 62, 80));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 11));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        SwingUtil.makeOpaque(b);
        b.setBorder(BorderFactory.createEmptyBorder(4, 9, 4, 9));
    }

    private void snapshotAndRender() {
        allRows.clear();
        int cols = model.getColumnCount();
        for (int r = 0; r < model.getRowCount(); r++) {
            Object[] row = new Object[cols];
            for (int c = 0; c < cols; c++) {
                row[c] = model.getValueAt(r, c);
            }
            allRows.add(row);
        }
        table.putClientProperty("allRows", allRows);
        currentPage = 1;
        renderPage();
    }

    private int getPageSize() {
        String sel = String.valueOf(cmbPageSize.getSelectedItem());
        if ("Semua".equalsIgnoreCase(sel)) return Math.max(1, allRows.size());
        try { return Integer.parseInt(sel); } catch (Exception e) { return 20; }
    }

    private int getTotalPages() {
        if (allRows.isEmpty()) return 1;
        int size = getPageSize();
        return Math.max(1, (int) Math.ceil((double) allRows.size() / size));
    }

    private void renderPage() {
        int totalPages = getTotalPages();
        if (currentPage > totalPages) currentPage = totalPages;
        if (currentPage < 1) currentPage = 1;

        int pageSize = getPageSize();
        int start = (currentPage - 1) * pageSize;
        int end = Math.min(allRows.size(), start + pageSize);

        isPaging = true;
        try {
            model.setRowCount(0);
            for (int i = start; i < end; i++) {
                model.addRow(allRows.get(i));
            }
        } finally {
            isPaging = false;
        }

        lblInfo.setText("Hal " + currentPage + " / " + totalPages + " (" + allRows.size() + " data)");
        btnFirst.setEnabled(currentPage > 1);
        btnPrev.setEnabled(currentPage > 1);
        btnNext.setEnabled(currentPage < totalPages);
        btnLast.setEnabled(currentPage < totalPages);
    }

    /** Membungkus JScrollPane + JTable dengan pagination bar di bagian bawahnya. */
    public static JPanel wrap(JScrollPane scrollPane, JTable table) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(scrollPane, BorderLayout.CENTER);
        wrapper.add(new PanelPagination(table), BorderLayout.SOUTH);
        return wrapper;
    }

    /** Menempelkan PanelPagination langsung ke container BorderLayout yang berisi JScrollPane. */
    public static void attachToBorderContainer(Container parent, JScrollPane scrollPane, JTable table) {
        parent.remove(scrollPane);
        parent.add(wrap(scrollPane, table), BorderLayout.CENTER);
        parent.revalidate();
        parent.repaint();
    }
}
