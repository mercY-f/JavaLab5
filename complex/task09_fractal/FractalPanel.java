import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class FractalPanel extends JPanel {
    public enum FractalType {
        TREE("Фрактальное дерево"),
        KOCH("Снежинка Коха");

        final String title;
        FractalType(String title) {
            this.title = title;
        }
        @Override
        public String toString() {
            return title;
        }
    }

    private FractalType type = FractalType.TREE;
    private int depth = 8;

    public FractalPanel() {
        setPreferredSize(new Dimension(720, 500));
        setBackground(new Color(18, 22, 30));
    }

    public void setFractalType(FractalType type) {
        this.type = type;
        if (type == FractalType.KOCH && depth > 5) {
            depth = 4;
        }
        repaint();
    }

    public void setDepth(int depth) {
        this.depth = Math.max(0, depth);
        repaint();
    }

    public int getDepth() {
        return depth;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (type == FractalType.TREE) {
            int treeDepth = Math.min(depth, 11);
            drawTree(g2, getWidth() / 2.0, getHeight() - 35.0, -90.0, Math.min(getWidth(), getHeight()) * 0.22, treeDepth);
        } else {
            int kochDepth = Math.min(depth, 5);
            double size = Math.min(getWidth(), getHeight()) * 0.58;
            double h = size * Math.sqrt(3) / 2.0;
            double cx = getWidth() / 2.0;
            double cy = getHeight() / 2.0 + h * 0.14;
            double x1 = cx - size / 2.0;
            double y1 = cy + h / 3.0;
            double x2 = cx + size / 2.0;
            double y2 = cy + h / 3.0;
            double x3 = cx;
            double y3 = cy - 2.0 * h / 3.0;

            g2.setColor(new Color(120, 210, 255));
            g2.setStroke(new BasicStroke(1.5f));
            drawKoch(g2, x1, y1, x2, y2, kochDepth);
            drawKoch(g2, x2, y2, x3, y3, kochDepth);
            drawKoch(g2, x3, y3, x1, y1, kochDepth);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.drawString(type.title + " | Глубина: " + depth, 16, 26);
        g2.dispose();
    }

    private void drawTree(Graphics2D g2, double x1, double y1, double angleDeg, double length, int level) {
        if (level <= 0 || length < 1.5) return;
        double rad = Math.toRadians(angleDeg);
        double x2 = x1 + Math.cos(rad) * length;
        double y2 = y1 + Math.sin(rad) * length;

        float hue = level <= 2 ? 0.34f : 0.08f;
        float bri = level <= 2 ? 0.85f : 0.55f + 0.04f * level;
        g2.setColor(Color.getHSBColor(hue, 0.7f, Math.min(1f, bri)));
        g2.setStroke(new BasicStroke(Math.max(1f, level * 0.9f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine((int) Math.round(x1), (int) Math.round(y1), (int) Math.round(x2), (int) Math.round(y2));

        drawTree(g2, x2, y2, angleDeg - 24.0, length * 0.74, level - 1);
        drawTree(g2, x2, y2, angleDeg + 24.0, length * 0.74, level - 1);
    }

    private void drawKoch(Graphics2D g2, double x1, double y1, double x5, double y5, int level) {
        if (level == 0) {
            g2.drawLine((int) Math.round(x1), (int) Math.round(y1), (int) Math.round(x5), (int) Math.round(y5));
            return;
        }
        double dx = (x5 - x1) / 3.0;
        double dy = (y5 - y1) / 3.0;
        double x2 = x1 + dx;
        double y2 = y1 + dy;
        double x4 = x1 + 2 * dx;
        double y4 = y1 + 2 * dy;
        double cos60 = 0.5;
        double sin60 = Math.sqrt(3) / 2.0;
        double x3 = x2 + dx * cos60 + dy * sin60;
        double y3 = y2 - dx * sin60 + dy * cos60;

        drawKoch(g2, x1, y1, x2, y2, level - 1);
        drawKoch(g2, x2, y2, x3, y3, level - 1);
        drawKoch(g2, x3, y3, x4, y4, level - 1);
        drawKoch(g2, x4, y4, x5, y5, level - 1);
    }
}
