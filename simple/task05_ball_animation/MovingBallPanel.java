import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MovingBallPanel extends JPanel {
    private double x = 80;
    private double y = 80;
    private double vx = 4.2;
    private double vy = 3.1;
    private final int radius = 28;
    private final Timer timer;

    public MovingBallPanel() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(new Color(24, 28, 36));
        timer = new Timer(16, e -> step());
        timer.start();
    }

    public void step() {
        int w = Math.max(getWidth(), 600);
        int h = Math.max(getHeight(), 400);

        x += vx;
        y += vy;

        if (x - radius < 0) {
            x = radius;
            vx = Math.abs(vx);
        } else if (x + radius > w) {
            x = w - radius;
            vx = -Math.abs(vx);
        }

        if (y - radius < 0) {
            y = radius;
            vy = Math.abs(vy);
        } else if (y + radius > h) {
            y = h - radius;
            vy = -Math.abs(vy);
        }
        repaint();
    }

    public boolean toggleRunning() {
        if (timer.isRunning()) {
            timer.stop();
            return false;
        }
        timer.start();
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ix = (int) Math.round(x - radius);
        int iy = (int) Math.round(y - radius);
        int d = radius * 2;

        RadialGradientPaint paint = new RadialGradientPaint(
            new Point2D.Double(x - radius * 0.3, y - radius * 0.3),
            radius,
            new float[] {0f, 1f},
            new Color[] {new Color(255, 220, 120), new Color(230, 80, 40)}
        );
        g2.setPaint(paint);
        g2.fillOval(ix, iy, d, d);

        g2.dispose();
    }
}
