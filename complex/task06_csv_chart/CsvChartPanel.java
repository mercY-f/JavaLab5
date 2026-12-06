import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class CsvChartPanel extends JPanel {
    private final List<String> categories = new ArrayList<>();
    private final List<String> seriesNames = new ArrayList<>();
    private final List<List<Double>> seriesValues = new ArrayList<>();
    private final Color[] colors = {
        new Color(52, 120, 246),
        new Color(234, 67, 53),
        new Color(52, 168, 83),
        new Color(251, 188, 5)
    };
    private String chartTitle = "График из CSV";

    public CsvChartPanel() {
        setPreferredSize(new Dimension(740, 440));
        setBackground(Color.WHITE);
    }

    public void loadCsv(File file) throws IOException {
        List<String> newCats = new ArrayList<>();
        List<String> newNames = new ArrayList<>();
        List<List<Double>> newSeries = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String headerLine = br.readLine();
            if (headerLine == null) {
                throw new IOException("Пустой CSV файл");
            }
            String[] headers = headerLine.split(",");
            if (headers.length < 2) {
                throw new IOException("CSV должен содержать минимум 2 столбца");
            }
            for (int c = 1; c < headers.length; c++) {
                newNames.add(headers[c].trim());
                newSeries.add(new ArrayList<>());
            }
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length < headers.length) continue;
                newCats.add(parts[0].trim());
                for (int c = 1; c < headers.length; c++) {
                    newSeries.get(c - 1).add(Double.parseDouble(parts[c].trim()));
                }
            }
        }
        if (newCats.isEmpty()) {
            throw new IOException("В CSV нет строк с данными");
        }
        categories.clear();
        categories.addAll(newCats);
        seriesNames.clear();
        seriesNames.addAll(newNames);
        seriesValues.clear();
        seriesValues.addAll(newSeries);
        chartTitle = "График данных из файла: " + file.getName();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(35, 40, 50));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString(chartTitle, 65, 28);

        if (categories.isEmpty() || seriesValues.isEmpty()) {
            g2.drawString("Нет загруженных данных", 65, 80);
            g2.dispose();
            return;
        }

        int left = 65;
        int right = 35;
        int top = 55;
        int bottom = 60;
        int chartW = getWidth() - left - right;
        int chartH = getHeight() - top - bottom;

        double maxVal = 1.0;
        for (List<Double> series : seriesValues) {
            for (double v : series) {
                if (v > maxVal) maxVal = v;
            }
        }
        maxVal = Math.ceil(maxVal / 10.0) * 10.0;

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i <= 5; i++) {
            double ratio = (double) i / 5;
            int y = top + chartH - (int) Math.round(ratio * chartH);
            g2.setColor(new Color(232, 236, 242));
            g2.drawLine(left, y, left + chartW, y);
            String lbl = String.format("%.0f", ratio * maxVal);
            g2.setColor(new Color(90, 95, 105));
            g2.drawString(lbl, left - fm.stringWidth(lbl) - 8, y + 4);
        }

        g2.setColor(new Color(70, 75, 85));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(left, top, left, top + chartH);
        g2.drawLine(left, top + chartH, left + chartW, top + chartH);

        int n = categories.size();
        for (int i = 0; i < n; i++) {
            int x = n == 1 ? left + chartW / 2 : left + (int) Math.round((double) i * chartW / (n - 1));
            String cat = categories.get(i);
            g2.setColor(new Color(60, 65, 75));
            g2.drawString(cat, x - fm.stringWidth(cat) / 2, top + chartH + 20);
        }

        for (int s = 0; s < seriesValues.size(); s++) {
            List<Double> vals = seriesValues.get(s);
            Color c = colors[s % colors.length];
            int[] px = new int[n];
            int[] py = new int[n];
            for (int i = 0; i < n; i++) {
                px[i] = n == 1 ? left + chartW / 2 : left + (int) Math.round((double) i * chartW / (n - 1));
                py[i] = top + chartH - (int) Math.round((vals.get(i) / maxVal) * chartH);
            }
            g2.setColor(c);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawPolyline(px, py, n);
            for (int i = 0; i < n; i++) {
                g2.fillOval(px[i] - 4, py[i] - 4, 8, 8);
            }
        }

        int legX = left;
        int legY = getHeight() - 18;
        for (int s = 0; s < seriesNames.size(); s++) {
            g2.setColor(colors[s % colors.length]);
            g2.fillRect(legX, legY - 10, 14, 10);
            g2.setColor(new Color(40, 45, 55));
            g2.drawString(seriesNames.get(s), legX + 20, legY);
            legX += fm.stringWidth(seriesNames.get(s)) + 45;
        }
        g2.dispose();
    }
}
