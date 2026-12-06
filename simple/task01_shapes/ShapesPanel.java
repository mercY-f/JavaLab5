import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class ShapesPanel extends JPanel {
    public ShapesPanel() {
        setPreferredSize(new Dimension(640, 360));
        setBackground(new Color(245, 247, 250));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Круг
        g2.setColor(new Color(66, 133, 244));
        g2.fillOval(50, 80, 140, 140);
        g2.setColor(new Color(30, 80, 170));
        g2.setStroke(new BasicStroke(3f));
        g2.drawOval(50, 80, 140, 140);

        // Квадрат
        g2.setColor(new Color(52, 168, 83));
        g2.fillRect(250, 80, 140, 140);
        g2.setColor(new Color(25, 110, 45));
        g2.drawRect(250, 80, 140, 140);

        // Треугольник
        Polygon triangle = new Polygon(
            new int[] {520, 445, 595},
            new int[] {80, 220, 220},
            3
        );
        g2.setColor(new Color(234, 67, 53));
        g2.fillPolygon(triangle);
        g2.setColor(new Color(165, 35, 25));
        g2.drawPolygon(triangle);

        // Подписи фигур
        g2.setColor(new Color(40, 45, 55));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Круг", 98, 255);
        g2.drawString("Квадрат", 287, 255);
        g2.drawString("Треугольник", 470, 255);

        g2.dispose();
    }
}
