import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class FunctionPlotPanel extends JPanel {
    public enum FunctionType {
        SIN("y = sin(x)"),
        COS("y = cos(x)"),
        WAVE("y = sin(x) + 0.5 * cos(2x)"),
        PARABOLA("y = 0.1 * x^2 - 1");

        final String label;
        FunctionType(String label) {
            this.label = label;
        }
        @Override
        public String toString() {
            return label;
        }
    }

    private FunctionType currentFunction = FunctionType.SIN;

    public FunctionPlotPanel() {
        setPreferredSize(new Dimension(720, 440));
        setBackground(Color.WHITE);
    }

    public void setFunction(FunctionType type) {
        this.currentFunction = type;
        repaint();
    }

    private double eval(double x) {
        switch (currentFunction) {
            case COS:
                return Math.cos(x);
            case WAVE:
                return Math.sin(x) + 0.5 * Math.cos(2 * x);
            case PARABOLA:
                return 0.1 * x * x - 1.0;
            case SIN:
            default:
                return Math.sin(x);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int pad = 55;
        int w = getWidth() - 2 * pad;
        int h = getHeight() - 2 * pad;
        double xMin = -2.0 * Math.PI;
        double xMax = 2.0 * Math.PI;
        double yMin = -2.0;
        double yMax = 2.0;

        // Координатная сетка
        g2.setColor(new Color(235, 238, 244));
        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
        for (int i = -4; i <= 4; i++) {
            double xv = i * Math.PI / 2.0;
            int sx = pad + (int) Math.round((xv - xMin) / (xMax - xMin) * w);
            g2.setColor(new Color(235, 238, 244));
            g2.drawLine(sx, pad, sx, pad + h);
            g2.setColor(new Color(100, 105, 115));
            String lbl = (i == 0) ? "0" : String.format("%.1f", xv);
            g2.drawString(lbl, sx - 10, pad + h + 16);
        }
        for (double yv = yMin; yv <= yMax + 0.001; yv += 0.5) {
            int sy = pad + h - (int) Math.round((yv - yMin) / (yMax - yMin) * h);
            g2.setColor(new Color(235, 238, 244));
            g2.drawLine(pad, sy, pad + w, sy);
            g2.setColor(new Color(100, 105, 115));
            g2.drawString(String.format("%.1f", yv), pad - 34, sy + 4);
        }

        // Главные оси X и Y
        int zeroX = pad + (int) Math.round((0 - xMin) / (xMax - xMin) * w);
        int zeroY = pad + h - (int) Math.round((0 - yMin) / (yMax - yMin) * h);
        g2.setColor(new Color(60, 65, 75));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(pad, zeroY, pad + w, zeroY);
        g2.drawLine(zeroX, pad, zeroX, pad + h);
        g2.drawString("X", pad + w + 8, zeroY + 4);
        g2.drawString("Y", zeroX + 6, pad - 6);

        // Кривая графика
        Path2D.Double path = new Path2D.Double();
        int steps = Math.max(200, w);
        boolean started = false;
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            double x = xMin + t * (xMax - xMin);
            double y = eval(x);
            double sx = pad + t * w;
            double sy = pad + h - ((y - yMin) / (yMax - yMin) * h);
            if (!started) {
                path.moveTo(sx, sy);
                started = true;
            } else {
                path.lineTo(sx, sy);
            }
        }
        g2.setColor(new Color(220, 65, 55));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(path);

        g2.setColor(new Color(35, 40, 50));
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString("График функции: " + currentFunction.label, pad, 28);
        g2.dispose();
    }
}
