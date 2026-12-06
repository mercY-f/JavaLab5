import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class SnowfallPanel extends JPanel {
    private static class Snowflake {
        double x, y, radius, speedY, swayAmp, swayFreq, phase;
    }

    private final List<Snowflake> flakes = new ArrayList<>();
    private final Random random = new Random();
    private double wind = 0.6;
    private final Timer timer;

    public SnowfallPanel() {
        setPreferredSize(new Dimension(700, 460));
        for (int i = 0; i < 90; i++) {
            flakes.add(createFlake(random.nextInt(460)));
        }
        timer = new Timer(20, e -> step());
        timer.start();
    }

    private Snowflake createFlake(double startY) {
        Snowflake f = new Snowflake();
        f.x = random.nextDouble() * 700;
        f.y = startY;
        f.radius = 2.5 + random.nextDouble() * 5.5;
        f.speedY = 0.8 + f.radius * 0.35;
        f.swayAmp = 0.3 + random.nextDouble() * 0.9;
        f.swayFreq = 0.02 + random.nextDouble() * 0.03;
        f.phase = random.nextDouble() * Math.PI * 2;
        return f;
    }

    public void setWind(double wind) {
        this.wind = wind;
    }

    public boolean toggleRunning() {
        if (timer.isRunning()) {
            timer.stop();
            return false;
        }
        timer.start();
        return true;
    }

    private void step() {
        int w = Math.max(getWidth(), 700);
        int h = Math.max(getHeight(), 460);
        for (Snowflake f : flakes) {
            f.phase += f.swayFreq;
            f.y += f.speedY;
            f.x += wind + Math.sin(f.phase) * f.swayAmp;
            if (f.y - f.radius > h) {
                f.y = -f.radius;
                f.x = random.nextDouble() * w;
            }
            if (f.x < -10) f.x = w + 10;
            if (f.x > w + 10) f.x = -10;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        g2.setPaint(new GradientPaint(0, 0, new Color(12, 22, 48), 0, h, new Color(36, 62, 108)));
        g2.fillRect(0, 0, w, h);

        // Сугроб внизу
        g2.setColor(new Color(235, 242, 255));
        g2.fillOval(-40, h - 45, w + 80, 90);

        for (Snowflake f : flakes) {
            g2.setColor(new Color(255, 255, 255, 215));
            if (f.radius > 5.0) {
                drawStarFlake(g2, f.x, f.y, f.radius);
            } else {
                int d = (int) Math.round(f.radius * 2);
                g2.fillOval((int) Math.round(f.x - f.radius), (int) Math.round(f.y - f.radius), d, d);
            }
        }

        g2.dispose();
    }

    private void drawStarFlake(Graphics2D g2, double cx, double cy, double r) {
        g2.setStroke(new BasicStroke(1.3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 0; i < 3; i++) {
            double a = i * Math.PI / 3.0;
            int dx = (int) Math.round(r * Math.cos(a));
            int dy = (int) Math.round(r * Math.sin(a));
            g2.drawLine((int) cx - dx, (int) cy - dy, (int) cx + dx, (int) cy + dy);
        }
    }
}
