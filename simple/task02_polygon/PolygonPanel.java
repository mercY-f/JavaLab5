import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PolygonPanel extends JPanel {
    private int sides = 6;

    public PolygonPanel() {
        setPreferredSize(new Dimension(540, 440));
        setBackground(Color.WHITE);
    }

    public int getSides() {
        return sides;
    }

    public void setSides(int sides) {
        if (sides < 3) {
            throw new IllegalArgumentException("Количество вершин должно быть >= 3");
        }
        this.sides = sides;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int radius = Math.min(getWidth(), getHeight()) / 2 - 55;

        Polygon polygon = new Polygon();
        for (int i = 0; i < sides; i++) {
            double angle = -Math.PI / 2.0 + 2.0 * Math.PI * i / sides;
            int x = (int) Math.round(cx + radius * Math.cos(angle));
            int y = (int) Math.round(cy + radius * Math.sin(angle));
            polygon.addPoint(x, y);
        }

        g2.setColor(new Color(100, 160, 240, 120));
        g2.fillPolygon(polygon);

        g2.setColor(new Color(30, 90, 180));
        g2.setStroke(new BasicStroke(2.5f));
        g2.drawPolygon(polygon);

        g2.setColor(new Color(220, 60, 50));
        for (int i = 0; i < polygon.npoints; i++) {
            g2.fillOval(polygon.xpoints[i] - 4, polygon.ypoints[i] - 4, 8, 8);
        }

        g2.setColor(new Color(40, 40, 40));
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString("Многоугольник: n = " + sides, 16, 28);

        g2.dispose();
    }
}
