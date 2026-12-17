package gym.komponen;

import gym.koneksi.SessionUser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * Sidebar navigasi utama dengan section accordion (buka/tutup) agar ringkas.
 */
public class PanelSidebar extends JPanel {

    public interface MenuClickListener {
        void onMenuClick(String key);
    }

    private static final Color BG_SIDEBAR = new Color(34, 49, 63);
    private static final Color BG_ITEM = new Color(44, 62, 80);
    private static final Color BG_SECTION = new Color(38, 55, 71);
    private static final Color BG_HOVER = new Color(52, 152, 219);
    private static final Color FG_TEXT = new Color(236, 240, 241);

    private final JPanel listPanel = new JPanel();
    private final MenuClickListener listener;

    public PanelSidebar(MenuClickListener listener) {
        this.listener = listener;
        setLayout(new BorderLayout());
        setBackground(BG_SIDEBAR);
        setPreferredSize(new Dimension(245, 0));

        ImageIcon sideLogo = SwingUtil.loadScaledIcon("/gym/assets/logo_dark_square.png", 72, 72);
        if (sideLogo != null) {
            JPanel brandBox = new JPanel(new BorderLayout());
            brandBox.setBackground(new Color(35, 31, 32));
            brandBox.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(52, 73, 94)),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)
            ));
            brandBox.add(new JLabel(sideLogo, SwingConstants.CENTER), BorderLayout.CENTER);
            add(brandBox, BorderLayout.NORTH);
        }

        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG_SIDEBAR);
        listPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 14, 10));

        String role = SessionUser.getRole();
        boolean isAdmin = "Admin".equalsIgnoreCase(role);
        boolean isKasir = "Kasir".equalsIgnoreCase(role);
        boolean isResep = "Resepsionis".equalsIgnoreCase(role);

        addItem(listPanel, "dashboard", "  Dashboard Home", new Color(46, 204, 113));
        addItem(listPanel, "panduan", "  Panduan Penggunaan", new Color(22, 160, 133));

        if (isAdmin || isResep) {
            JPanel secMaster = addCollapsibleSection("MASTER DATA", false);
            addItem(secMaster, "member", "  Data Member", null);
            addItem(secMaster, "trainer", "  Data Personal Trainer", null);
            if (isAdmin) addItem(secMaster, "karyawan", "  Data Karyawan", null);
            if (isAdmin) addItem(secMaster, "paket", "  Paket Membership", null);
            addItem(secMaster, "kelas", "  Data Kelas", null);
            addItem(secMaster, "alat", "  Inventaris Alat Gym", null);
        }

        JPanel secTrans = addCollapsibleSection("TRANSAKSI & OPERASIONAL", true);
        if (isAdmin || isResep) {
            addItem(secTrans, "pendaftaran", "  Pendaftaran Membership", null);
            addItem(secTrans, "jadwal", "  Jadwal Kelas & Trainer", null);
            addItem(secTrans, "sesi_pt", "  Sesi Privat PT", null);
            addItem(secTrans, "progres", "  Progres Tubuh Member", null);
            addItem(secTrans, "presensi_pelanggan", "  Presensi Pelanggan", null);
            addItem(secTrans, "presensi_karyawan", "  Presensi Karyawan", null);
        }
        if (isAdmin || isKasir) {
            addItem(secTrans, "billing", "  Billing / Pembayaran", null);
            addItem(secTrans, "penjualan", "  POS Penjualan Produk", null);
            addItem(secTrans, "pengeluaran", "  Pengeluaran Operasional", null);
        }

        JPanel secLap = addCollapsibleSection("LAPORAN / REPORT", false);
        if (isAdmin || isResep) {
            addItem(secLap, "lap_member", "  Lap. Data Pelanggan", null);
            addItem(secLap, "lap_trainer", "  Lap. Data Pelatih", null);
            addItem(secLap, "lap_paket", "  Lap. Paket Keanggotaan", null);
            addItem(secLap, "lap_transaksi", "  Lap. Transaksi Membership", null);
            addItem(secLap, "lap_kelas", "  Lap. Data Kelas Fitness", null);
            addItem(secLap, "lap_jadwal", "  Lap. Data Jadwal Kelas", null);
            addItem(secLap, "lap_presensi_karyawan", "  Lap. Presensi Karyawan", null);
            addItem(secLap, "lap_presensi_pelanggan", "  Lap. Presensi Pelanggan", null);
            addItem(secLap, "lap_alat", "  Lap. Inventaris Alat Gym", null);
            addItem(secLap, "lap_komisi", "  Lap. Komisi Trainer", null);
        }
        if (isAdmin || isKasir) {
            addItem(secLap, "lap_pembayaran", "  Lap. Data Pembayaran", null);
            addItem(secLap, "lap_keuangan", "  Lap. Keuangan (Laba Rugi)", null);
        }

        if (isAdmin) {
            JPanel secAdm = addCollapsibleSection("ADMINISTRASI", false);
            addItem(secAdm, "user", "  Manajemen User & Role", null);
        }

        listPanel.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_SIDEBAR);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        styleScrollBar(scroll.getVerticalScrollBar());
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel addCollapsibleSection(final String title, boolean expandedByDefault) {
        listPanel.add(Box.createVerticalStrut(8));
        final JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BG_SIDEBAR);
        content.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.setVisible(expandedByDefault);

        final JButton headerBtn = new JButton(title);
        headerBtn.setIcon(createArrowIcon(expandedByDefault));
        headerBtn.setIconTextGap(8);
        headerBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        headerBtn.setForeground(new Color(189, 195, 199));
        headerBtn.setBackground(BG_SECTION);
        headerBtn.setHorizontalAlignment(SwingConstants.LEFT);
        headerBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        headerBtn.setPreferredSize(new Dimension(220, 30));
        headerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        SwingUtil.makeOpaque(headerBtn);
        headerBtn.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 8));

        headerBtn.addActionListener(e -> {
            boolean next = !content.isVisible();
            content.setVisible(next);
            headerBtn.setIcon(createArrowIcon(next));
            listPanel.revalidate();
            listPanel.repaint();
        });

        listPanel.add(headerBtn);
        listPanel.add(Box.createVerticalStrut(3));
        listPanel.add(content);
        return content;
    }

    private javax.swing.Icon createArrowIcon(final boolean expanded) {
        return new javax.swing.Icon() {
            @Override public int getIconWidth() { return 10; }
            @Override public int getIconHeight() { return 10; }
            @Override public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(189, 195, 199));
                if (expanded) {
                    g2.fillPolygon(new int[]{x + 1, x + 9, x + 5}, new int[]{y + 3, y + 3, y + 8}, 3);
                } else {
                    g2.fillPolygon(new int[]{x + 3, x + 3, x + 8}, new int[]{y + 1, y + 9, y + 5}, 3);
                }
                g2.dispose();
            }
        };
    }

    private void addItem(JPanel target, final String key, String text, final Color customBg) {
        final Color normalBg = customBg != null ? customBg : BG_ITEM;
        final JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", customBg != null ? Font.BOLD : Font.PLAIN, 12));
        btn.setForeground(customBg != null ? Color.WHITE : FG_TEXT);
        btn.setBackground(normalBg);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 33));
        btn.setPreferredSize(new Dimension(220, 33));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        SwingUtil.makeOpaque(btn);
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { if (customBg == null) btn.setBackground(BG_HOVER); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(normalBg); }
        });
        btn.addActionListener(e -> { if (listener != null) listener.onMenuClick(key); });

        target.add(btn);
        target.add(Box.createVerticalStrut(3));
    }

    private void styleScrollBar(JScrollBar sb) {
        sb.setPreferredSize(new Dimension(8, 0));
        sb.setBackground(BG_SIDEBAR);
        sb.setUI(new BasicScrollBarUI() {
            @Override protected void configureScrollBarColors() {
                this.thumbColor = new Color(74, 98, 120);
                this.trackColor = BG_SIDEBAR;
            }
            @Override protected JButton createDecreaseButton(int o) { return zeroButton(); }
            @Override protected JButton createIncreaseButton(int o) { return zeroButton(); }
            private JButton zeroButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }
            @Override protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
                g.setColor(BG_SIDEBAR);
                g.fillRect(r.x, r.y, r.width, r.height);
            }
            @Override protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
                if (r.isEmpty() || !sb.isEnabled()) return;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDragging || isThumbRollover() ? BG_HOVER : new Color(74, 98, 120));
                g2.fillRoundRect(r.x + 1, r.y + 2, r.width - 2, r.height - 4, 6, 6);
                g2.dispose();
            }
        });
    }
}
