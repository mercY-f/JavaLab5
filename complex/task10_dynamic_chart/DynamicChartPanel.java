import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.LinkedList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class DynamicChartPanel extends JPanel {
    private static final int MAX_POINTS = 60;
    private final LinkedList<Double> values = new LinkedList<>();
    private final Random random = new Random();
    private double phase = 0.0;
    private final Timer timer;

    public DynamicChartPanel() {
        setPreferredSize(new Dimension(740, 420));
        setBackground(new Color(20, 24, 32));
        for (int i = 0; i < MAX_POINTS; i++) {
            values.add(nextSample());
        }
        timer = new Timer(100, e -> updateChart());
        timer.start();
    }

    private double nextSample() {
        phase += 0.22;
        double base = 50.0 + 25.0 * Math.sin(phase) + 10.0 * Math.cos(phase * 0.45);
        double noise = (random.nextDouble() - 0.5) * 12.0;
        return Math.max(0.0, Math.min(100.0, base + noise));
    }

    public void updateChart() {
        if (values.size() >= MAX_POINTS) {
            values.removeFirst();
        }
        values.addLast(nextSample());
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

    public void setUpdateDelay(int delayMs) {
        timer.setDelay(Math.max(20, delayMs));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int left = 60;
        int right = 30;
        int top = 50;
        int bottom = 45;
        int chartW = getWidth() - left - right;
        int chartH = getHeight() - top - bottom;

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i <= 5; i++) {
            int val = i * 20;
            int y = top + chartH - (int) Math.round((val / 100.0) * chartH);
            g2.setColor(new Color(45, 52, 68));
            g2.drawLine(left, y, left + chartW, y);
            String lbl = String.valueOf(val);
            g2.setColor(new Color(170, 180, 195));
            g2.drawString(lbl, left - fm.stringWidth(lbl) - 8, y + 4);
        }

        g2.setColor(new Color(120, 130, 150));
        g2.drawLine(left, top, left, top + chartH);
        g2.drawLine(left, top + chartH, left + chartW, top + chartH);

        int n = values.size();
        if (n >= 2) {
            int[] px = new int[n];
            int[] py = new int[n];
            for (int i = 0; i < n; i++) {
                px[i] = left + (int) Math.round((double) i * chartW / (MAX_POINTS - 1));
                py[i] = top + chartH - (int) Math.round((values.get(i) / 100.0) * chartH);
            }
            g2.setColor(new Color(56, 189, 248));
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawPolyline(px, py, n);

            int lastX = px[n - 1];
            int lastY = py[n - 1];
            g2.setColor(new Color(250, 204, 21));
            g2.fillOval(lastX - 5, lastY - 5, 10, 10);
        }

        double current = values.isEmpty() ? 0 : values.getLast();
        double sum = 0;
        for (double v : values) sum += v;
        double avg = values.isEmpty() ? 0 : sum / values.size();

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString(String.format("Динамический график  |  Текущее: %.1f  |  Среднее: %.1f", current, avg), left, 28);
        g2.dispose();
    }
}
