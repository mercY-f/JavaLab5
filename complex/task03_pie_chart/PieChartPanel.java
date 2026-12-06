import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;
import javax.swing.JPanel;

public class PieChartPanel extends JPanel {
    private final String[] labels;
    private final double[] values;
    private final Color[] colors = {
        new Color(66, 133, 244),
        new Color(52, 168, 83),
        new Color(251, 188, 5),
        new Color(234, 67, 53),
        new Color(155, 89, 182),
        new Color(26, 188, 156)
    };
    private int hoveredIndex = -1;

    public PieChartPanel(String[] labels, double[] values) {
        this.labels = labels;
        this.values = values;
        setPreferredSize(new Dimension(680, 420));
        setBackground(Color.WHITE);

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                updateHover(e.getX(), e.getY());
            }
        });
    }

    private void updateHover(int mx, int my) {
        int diameter = Math.min(getWidth() - 220, getHeight() - 80);
        int x0 = 40;
        int y0 = (getHeight() - diameter) / 2 + 10;
        double cx = x0 + diameter / 2.0;
        double cy = y0 + diameter / 2.0;
        double dx = mx - cx;
        double dy = my - cy;
        double dist = Math.hypot(dx, dy);
        if (dist > diameter / 2.0) {
            if (hoveredIndex != -1) {
                hoveredIndex = -1;
                repaint();
            }
            return;
        }
        double angle = Math.toDegrees(Math.atan2(-dy, dx));
        if (angle < 0) angle += 360.0;
        double total = 0;
        for (double v : values) total += v;
        double acc = 0;
        int found = -1;
        for (int i = 0; i < values.length; i++) {
            double extent = values[i] / total * 360.0;
            if (angle >= acc && angle <= acc + extent) {
                found = i;
                break;
            }
            acc += extent;
        }
        if (found != hoveredIndex) {
            hoveredIndex = found;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(35, 40, 50));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Круговая диаграмма: распределение языков программирования", 35, 30);

        double total = 0;
        for (double v : values) total += v;

        int diameter = Math.max(120, Math.min(getWidth() - 240, getHeight() - 90));
        int x0 = 40;
        int y0 = (getHeight() - diameter) / 2 + 10;

        double startAngle = 0;
        for (int i = 0; i < values.length; i++) {
            double extent = (values[i] / total) * 360.0;
            double offset = (i == hoveredIndex) ? 10.0 : 0.0;
            double midRad = Math.toRadians(startAngle + extent / 2.0);
            double ox = offset * Math.cos(midRad);
            double oy = -offset * Math.sin(midRad);

            Arc2D.Double arc = new Arc2D.Double(x0 + ox, y0 + oy, diameter, diameter, startAngle, extent, Arc2D.PIE);
            g2.setColor(colors[i % colors.length]);
            g2.fill(arc);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.draw(arc);

            if (extent > 16) {
                double lx = x0 + ox + diameter / 2.0 + diameter * 0.32 * Math.cos(midRad);
                double ly = y0 + oy + diameter / 2.0 - diameter * 0.32 * Math.sin(midRad);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                String pct = String.format("%.1f%%", values[i] / total * 100.0);
                g2.drawString(pct, (int) lx - 14, (int) ly + 4);
            }
            startAngle += extent;
        }

        // Легенда справа
        int legX = x0 + diameter + 40;
        int legY = y0 + 20;
        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        for (int i = 0; i < labels.length; i++) {
            int rowY = legY + i * 30;
            g2.setColor(colors[i % colors.length]);
            g2.fillRoundRect(legX, rowY, 18, 18, 4, 4);
            g2.setColor(i == hoveredIndex ? Color.BLACK : new Color(60, 65, 75));
            String text = String.format("%s (%.0f%%)", labels[i], values[i] / total * 100.0);
            g2.drawString(text, legX + 26, rowY + 14);
        }

        g2.dispose();
    }
}
