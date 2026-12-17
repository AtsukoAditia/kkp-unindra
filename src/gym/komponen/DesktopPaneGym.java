package gym.komponen;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;

public class DesktopPaneGym extends JDesktopPane {

    private String watermark = "Ikigai Fitness - FITNESS CENTER";
    private String subtitle = "Pilih menu di sebelah kiri untuk memulai";
    private Image bgLogo;

    public DesktopPaneGym() {
        setBackground(new Color(236, 240, 241));
        URL url = DesktopPaneGym.class.getResource("/gym/assets/logo_emblem_transparent.png");
        if (url != null) {
            bgLogo = new ImageIcon(url).getImage();
        }
    }

    public String getWatermark() { return watermark; }
    public void setWatermark(String s) { this.watermark = s; repaint(); }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String s) { this.subtitle = s; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(new Color(236, 240, 241));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        if (bgLogo != null) {
            int lw = 320;
            int lh = 220;
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.08f));
            g2d.drawImage(bgLogo, (getWidth() - lw) / 2, (getHeight() - lh) / 2, lw, lh, null);
            g2d.setComposite(AlphaComposite.SrcOver);
        }

        g2d.setColor(new Color(0, 0, 0, 15));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 42));
        FontMetrics fm = g2d.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(watermark)) / 2;
        int y = getHeight() / 2 - 30;
        g2d.drawString(watermark, x, y);

        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        fm = g2d.getFontMetrics();
        x = (getWidth() - fm.stringWidth(subtitle)) / 2;
        g2d.drawString(subtitle, x, y + 40);
        g2d.dispose();
    }
}
