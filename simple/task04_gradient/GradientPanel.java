import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class GradientPanel extends JPanel {
    private Color startColor = new Color(36, 123, 160);
    private Color endColor = new Color(243, 129, 129);
    private boolean diagonal = true;

    public GradientPanel() {
        setPreferredSize(new Dimension(600, 400));
    }

    public void setColors(Color startColor, Color endColor) {
        this.startColor = startColor;
        this.endColor = endColor;
        repaint();
    }

    public void setDiagonal(boolean diagonal) {
        this.diagonal = diagonal;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        GradientPaint paint = diagonal
            ? new GradientPaint(0, 0, startColor, w, h, endColor)
            : new GradientPaint(0, 0, startColor, 0, h, endColor);

        g2.setPaint(paint);
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(255, 255, 255, 230));
        g2.setFont(new Font("SansSerif", Font.BOLD, 24));
        String title = "Градиентный фон (GradientPaint)";
        int strW = g2.getFontMetrics().stringWidth(title);
        g2.drawString(title, (w - strW) / 2, h / 2);

        g2.dispose();
    }
}
