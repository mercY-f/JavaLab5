import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.LocalTime;
import javax.swing.JPanel;
import javax.swing.Timer;

public class ClockPanel extends JPanel {
    public ClockPanel() {
        setPreferredSize(new Dimension(420, 440));
        setBackground(new Color(245, 247, 252));
        Timer timer = new Timer(1000, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2 - 10;
        int radius = Math.min(getWidth(), getHeight()) / 2 - 45;

        // Циферблат (круг)
        g2.setColor(Color.WHITE);
        g2.fillOval(cx - radius, cy - radius, radius * 2, radius * 2);
        g2.setColor(new Color(45, 55, 72));
        g2.setStroke(new BasicStroke(4f));
        g2.drawOval(cx - radius, cy - radius, radius * 2, radius * 2);

        // Деления (линии) и цифры
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i < 60; i++) {
            double angle = Math.toRadians(i * 6 - 90);
            boolean isHour = (i % 5 == 0);
            int inner = isHour ? radius - 16 : radius - 8;
            int outer = radius - 3;
            int x1 = (int) Math.round(cx + inner * Math.cos(angle));
            int y1 = (int) Math.round(cy + inner * Math.sin(angle));
            int x2 = (int) Math.round(cx + outer * Math.cos(angle));
            int y2 = (int) Math.round(cy + outer * Math.sin(angle));
            g2.setStroke(new BasicStroke(isHour ? 2.5f : 1f));
            g2.drawLine(x1, y1, x2, y2);
        }
        for (int h = 1; h <= 12; h++) {
            double angle = Math.toRadians(h * 30 - 90);
            int textRadius = radius - 32;
            String label = String.valueOf(h);
            int tx = (int) Math.round(cx + textRadius * Math.cos(angle)) - fm.stringWidth(label) / 2;
            int ty = (int) Math.round(cy + textRadius * Math.sin(angle)) + fm.getAscent() / 2 - 2;
            g2.drawString(label, tx, ty);
        }

        LocalTime now = LocalTime.now();
        int sec = now.getSecond();
        int min = now.getMinute();
        int hour = now.getHour() % 12;

        // Часовая стрелка
        drawHand(g2, cx, cy, (hour + min / 60.0) * 30 - 90, radius * 0.52, 5.5f, new Color(35, 45, 60));
        // Минутная стрелка
        drawHand(g2, cx, cy, (min + sec / 60.0) * 6 - 90, radius * 0.74, 3.5f, new Color(55, 70, 95));
        // Секундная стрелка
        drawHand(g2, cx, cy, sec * 6 - 90, radius * 0.84, 1.8f, new Color(220, 50, 50));

        // Центральный круг
        g2.setColor(new Color(220, 50, 50));
        g2.fillOval(cx - 6, cy - 6, 12, 12);

        // Цифровое время снизу
        String timeText = String.format("%02d:%02d:%02d", now.getHour(), min, sec);
        g2.setColor(new Color(45, 55, 72));
        g2.setFont(new Font("Monospaced", Font.BOLD, 16));
        int tw = g2.getFontMetrics().stringWidth(timeText);
        g2.drawString(timeText, cx - tw / 2, cy + radius + 30);

        g2.dispose();
    }

    private void drawHand(Graphics2D g2, int cx, int cy, double angleDeg, double length, float width, Color color) {
        double rad = Math.toRadians(angleDeg);
        int xEnd = (int) Math.round(cx + length * Math.cos(rad));
        int yEnd = (int) Math.round(cy + length * Math.sin(rad));
        g2.setColor(color);
        g2.setStroke(new BasicStroke(width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(cx, cy, xEnd, yEnd);
    }
}
