import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class SimpleLineChartPanel extends JPanel {
    private final String[] labels;
    private final double[] values;

    public SimpleLineChartPanel(String[] labels, double[] values) {
        if (labels.length != values.length || labels.length < 2) {
            throw new IllegalArgumentException("Некорректные данные для линейной диаграммы");
        }
        this.labels = labels;
        this.values = values;
        setPreferredSize(new Dimension(680, 420));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int left = 65;
        int right = 35;
        int top = 50;
        int bottom = 55;
        int chartW = getWidth() - left - right;
        int chartH = getHeight() - top - bottom;

        double maxVal = 0;
        for (double v : values) {
            if (v > maxVal) maxVal = v;
        }
        maxVal = Math.ceil(maxVal / 10.0) * 10.0;
        if (maxVal <= 0) maxVal = 10;

        // Заголовок
        g2.setColor(new Color(35, 40, 50));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Простая линейная диаграмма: активность по дням недели", left, 28);

        // Сетка и подписи Y
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();
        int ticks = 5;
        for (int i = 0; i <= ticks; i++) {
            double ratio = (double) i / ticks;
            int y = top + chartH - (int) Math.round(ratio * chartH);
            g2.setColor(new Color(230, 234, 240));
            g2.drawLine(left, y, left + chartW, y);

            String yLabel = String.format("%.0f", ratio * maxVal);
            g2.setColor(new Color(90, 95, 105));
            g2.drawString(yLabel, left - fm.stringWidth(yLabel) - 8, y + 4);
        }

        // Оси
        g2.setColor(new Color(70, 75, 85));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(left, top, left, top + chartH);
        g2.drawLine(left, top + chartH, left + chartW, top + chartH);

        // Точки и соединяющие линии
        int[] px = new int[values.length];
        int[] py = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            px[i] = left + (int) Math.round((double) i * chartW / (values.length - 1));
            py[i] = top + chartH - (int) Math.round((values[i] / maxVal) * chartH);
        }

        g2.setColor(new Color(52, 120, 246));
        g2.setStroke(new BasicStroke(2.8f));
        g2.drawPolyline(px, py, values.length);

        for (int i = 0; i < values.length; i++) {
            g2.setColor(Color.WHITE);
            g2.fillOval(px[i] - 5, py[i] - 5, 10, 10);
            g2.setColor(new Color(52, 120, 246));
            g2.setStroke(new BasicStroke(2.2f));
            g2.drawOval(px[i] - 5, py[i] - 5, 10, 10);

            String valLabel = String.format("%.0f", values[i]);
            g2.setColor(new Color(40, 45, 55));
            g2.drawString(valLabel, px[i] - fm.stringWidth(valLabel) / 2, py[i] - 10);

            String xLabel = labels[i];
            g2.drawString(xLabel, px[i] - fm.stringWidth(xLabel) / 2, top + chartH + 22);
        }

        g2.dispose();
    }
}
