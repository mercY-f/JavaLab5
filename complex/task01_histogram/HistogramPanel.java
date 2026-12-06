import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class HistogramPanel extends JPanel {
    private int[] data = {18, 42, 27, 65, 51, 34, 78, 45, 29, 60};
    private final Color[] palette = {
        new Color(66, 133, 244),
        new Color(52, 168, 83),
        new Color(251, 188, 5),
        new Color(234, 67, 53),
        new Color(142, 68, 173)
    };

    public HistogramPanel() {
        setPreferredSize(new Dimension(700, 420));
        setBackground(Color.WHITE);
    }

    public void setData(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("Массив данных не может быть пустым");
        }
        this.data = data.clone();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int left = 60;
        int right = 30;
        int top = 50;
        int bottom = 50;
        int chartW = getWidth() - left - right;
        int chartH = getHeight() - top - bottom;

        int maxVal = 1;
        for (int v : data) {
            if (v > maxVal) maxVal = v;
        }
        int niceMax = ((maxVal + 9) / 10) * 10;
        if (niceMax <= 0) niceMax = 10;

        g2.setColor(new Color(35, 40, 50));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Гистограмма по данным массива", left, 28);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i <= 5; i++) {
            int val = niceMax * i / 5;
            int y = top + chartH - (chartH * i / 5);
            g2.setColor(new Color(232, 236, 242));
            g2.drawLine(left, y, left + chartW, y);
            String lbl = String.valueOf(val);
            g2.setColor(new Color(90, 95, 105));
            g2.drawString(lbl, left - fm.stringWidth(lbl) - 8, y + 4);
        }

        g2.setColor(new Color(70, 75, 85));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(left, top, left, top + chartH);
        g2.drawLine(left, top + chartH, left + chartW, top + chartH);

        int n = data.length;
        double slotW = (double) chartW / n;
        int barW = Math.max(8, (int) Math.round(slotW * 0.68));

        for (int i = 0; i < n; i++) {
            int value = Math.max(0, data[i]);
            int barH = (int) Math.round((double) value / niceMax * chartH);
            int x = left + (int) Math.round(i * slotW + (slotW - barW) / 2.0);
            int y = top + chartH - barH;

            Color fill = palette[i % palette.length];
            g2.setColor(fill);
            g2.fillRect(x, y, barW, barH);
            g2.setColor(fill.darker());
            g2.drawRect(x, y, barW, barH);

            String vStr = String.valueOf(data[i]);
            g2.setColor(new Color(40, 45, 55));
            g2.drawString(vStr, x + (barW - fm.stringWidth(vStr)) / 2, y - 5);

            String idxStr = "[" + i + "]";
            g2.drawString(idxStr, x + (barW - fm.stringWidth(idxStr)) / 2, top + chartH + 20);
        }

        g2.dispose();
    }
}
