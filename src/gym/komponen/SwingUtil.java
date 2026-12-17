package gym.komponen;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class SwingUtil {

    private static final Color DARK = new Color(44, 62, 80);

    public static void makeOpaque(JButton... buttons) {
        for (JButton b : buttons) {
            b.setOpaque(true);
            b.setContentAreaFilled(true);
            b.setBorderPainted(false);
            b.setFocusPainted(false);
            // Paksa pakai BasicButtonUI biar Windows L&F gak override warna
            b.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            b.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        }
    }

    public static void styleTableHeader(JTable table) {
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, v, s, f, r, c);
                lbl.setBackground(DARK);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                return lbl;
            }
        });
    }

    /**
     * Styles a report/CRUD table with consistent row height, alternating row tint,
     * and header styling.
     */
    public static void styleReportTable(JTable t, final Color accentColor) {
        t.setRowHeight(28);
        t.setGridColor(new Color(240, 240, 240));
        t.setSelectionBackground(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 40));
        t.setShowVerticalLines(false);
        t.setIntercellSpacing(new java.awt.Dimension(0, 1));
        javax.swing.table.JTableHeader h = t.getTableHeader();
        h.setFont(new Font("Segoe UI", Font.BOLD, 12));
        h.setBackground(DARK);
        h.setForeground(Color.WHITE);
        h.setPreferredSize(new java.awt.Dimension(0, 35));
        h.setBorder(BorderFactory.createEmptyBorder());
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean s, boolean f, int r, int c) {
                Component comp = super.getTableCellRendererComponent(tb, v, s, f, r, c);
                if (!s)
                    comp.setBackground(r % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return comp;
            }
        });
        styleTableHeader(t);
    }

    /**
     * Memuat resource gambar dan menskalakannya secara proporsional agar muat dalam
     * maxW x maxH.
     */
    public static ImageIcon loadScaledIcon(String resourcePath, int maxW, int maxH) {
        URL url = SwingUtil.class.getResource(resourcePath);
        if (url == null)
            return null;
        ImageIcon raw = new ImageIcon(url);
        int w = raw.getIconWidth();
        int h = raw.getIconHeight();
        if (w <= 0 || h <= 0)
            return null;
        double scale = Math.min((double) maxW / w, (double) maxH / h);
        int nw = Math.max(1, (int) Math.round(w * scale));
        int nh = Math.max(1, (int) Math.round(h * scale));
        Image scaled = raw.getImage().getScaledInstance(nw, nh, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    /** Mengembalikan icon utama aplikasi Ikigai Fitness. */
    public static Image loadAppIcon() {
        URL url = SwingUtil.class.getResource("/gym/assets/logo_green_square.png");
        return url != null ? new ImageIcon(url).getImage() : null;
    }

    /** Mengekspor isi JTable ke file CSV (kompatibel dengan Microsoft Excel). */
    public static void exportTableToCsv(Component parent, JTable table, String defaultFilename) {
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File(defaultFilename + ".csv"));
        if (fc.showSaveDialog(parent) != javax.swing.JFileChooser.APPROVE_OPTION)
            return;
        java.io.File file = fc.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new java.io.File(file.getAbsolutePath() + ".csv");
        }
        try (java.io.PrintWriter pw = new java.io.PrintWriter(
                new java.io.OutputStreamWriter(new java.io.FileOutputStream(file), "UTF-8"))) {
            pw.write('\uFEFF'); // BOM agar Excel membaca UTF-8 dengan benar
            javax.swing.table.TableModel m = table.getModel();
            for (int c = 0; c < m.getColumnCount(); c++) {
                if (c > 0)
                    pw.print(",");
                pw.print(csvEscape(m.getColumnName(c)));
            }
            pw.println();
            @SuppressWarnings("unchecked")
            java.util.List<Object[]> allRows = (java.util.List<Object[]>) table.getClientProperty("allRows");
            if (allRows != null) {
                for (Object[] row : allRows) {
                    for (int c = 0; c < m.getColumnCount(); c++) {
                        if (c > 0) pw.print(",");
                        Object val = c < row.length ? row[c] : "";
                        pw.print(csvEscape(val == null ? "" : val.toString()));
                    }
                    pw.println();
                }
            } else {
                for (int r = 0; r < m.getRowCount(); r++) {
                    for (int c = 0; c < m.getColumnCount(); c++) {
                        if (c > 0)
                            pw.print(",");
                        Object val = m.getValueAt(r, c);
                        pw.print(csvEscape(val == null ? "" : val.toString()));
                    }
                    pw.println();
                }
            }
            javax.swing.JOptionPane.showMessageDialog(parent, "Data berhasil diekspor ke:\n" + file.getAbsolutePath());
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(parent, "Gagal ekspor: " + ex.getMessage());
        }
    }

    private static String csvEscape(String s) {
        return "\"" + s.replace("\"", "\"\"") + "\"";
    }

    /** Mengubah JInternalFrame (termasuk yang memakai AbsoluteLayout) agar tampil full-page & rapi. */
    public static void makeResponsiveFullPage(javax.swing.JInternalFrame frame) {
        try {
            if (frame.getUI() instanceof javax.swing.plaf.basic.BasicInternalFrameUI) {
                ((javax.swing.plaf.basic.BasicInternalFrameUI) frame.getUI()).setNorthPane(null);
            }
            frame.setBorder(BorderFactory.createEmptyBorder());
        } catch (Exception ignored) {}

        java.awt.Container cp = frame.getContentPane();
        if (cp.getLayout() == null && cp.getComponentCount() >= 3) {
            Component cHeader = cp.getComponent(0);
            Component cInput = cp.getComponent(1);
            Component cScroll = cp.getComponent(2);

            int hHeader = Math.max(40, cHeader.getHeight());
            int hInput = Math.max(170, cInput.getHeight());
            cHeader.setPreferredSize(new java.awt.Dimension(0, hHeader));
            cInput.setPreferredSize(new java.awt.Dimension(0, hInput));

            javax.swing.JPanel topWrap = new javax.swing.JPanel(new java.awt.BorderLayout());
            topWrap.setBackground(Color.WHITE);
            topWrap.add(cHeader, java.awt.BorderLayout.NORTH);
            topWrap.add(cInput, java.awt.BorderLayout.CENTER);

            cp.removeAll();
            cp.setLayout(new java.awt.BorderLayout(0, 6));
            cp.setBackground(new Color(236, 240, 241));
            cp.add(topWrap, java.awt.BorderLayout.NORTH);
            if (cScroll instanceof javax.swing.JScrollPane) {
                javax.swing.JScrollPane sp = (javax.swing.JScrollPane) cScroll;
                if (sp.getViewport().getView() instanceof JTable) {
                    cp.add(PanelPagination.wrap(sp, (JTable) sp.getViewport().getView()), java.awt.BorderLayout.CENTER);
                } else {
                    cp.add(cScroll, java.awt.BorderLayout.CENTER);
                }
            } else {
                cp.add(cScroll, java.awt.BorderLayout.CENTER);
            }
            cp.revalidate();
            cp.repaint();
        } else {
            attachPaginationRecursively(cp);
        }
    }

    /** Memasang PanelPagination ke semua JScrollPane berisi JTable di dalam container. */
    public static void attachPaginationRecursively(java.awt.Container root) {
        if (root == null) return;
        Component[] children = root.getComponents();
        for (Component comp : children) {
            if (comp instanceof javax.swing.JScrollPane) {
                javax.swing.JScrollPane sp = (javax.swing.JScrollPane) comp;
                if (sp.getViewport().getView() instanceof JTable && !(root.getParent() instanceof PanelPagination)) {
                    JTable tbl = (JTable) sp.getViewport().getView();
                    if (tbl.getClientProperty("paginated") == null) {
                        tbl.putClientProperty("paginated", Boolean.TRUE);
                        if (root.getLayout() instanceof java.awt.BorderLayout) {
                            PanelPagination.attachToBorderContainer(root, sp, tbl);
                        }
                    }
                }
            } else if (comp instanceof java.awt.Container) {
                attachPaginationRecursively((java.awt.Container) comp);
            }
        }
    }
}
