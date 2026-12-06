import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class BubbleSortPanel extends JPanel {
    private final int[] array = new int[28];
    private final Random random = new Random();
    private int i = 0;
    private int j = 0;
    private int comparisons = 0;
    private int swaps = 0;
    private boolean sorted = false;
    private final Timer timer;

    public BubbleSortPanel() {
        setPreferredSize(new Dimension(760, 440));
        setBackground(new Color(24, 28, 36));
        shuffle();
        timer = new Timer(45, e -> stepSort());
    }

    public void shuffle() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
        for (int k = 0; k < array.length; k++) {
            array[k] = 15 + random.nextInt(320);
        }
        i = 0;
        j = 0;
        comparisons = 0;
        swaps = 0;
        sorted = false;
        repaint();
    }

    public boolean toggleRun() {
        if (sorted) {
            shuffle();
        }
        if (timer.isRunning()) {
            timer.stop();
            return false;
        }
        timer.start();
        return true;
    }

    public void setDelayMs(int delayMs) {
        timer.setDelay(Math.max(5, delayMs));
    }

    public void stepSort() {
        if (sorted) {
            timer.stop();
            return;
        }
        if (i < array.length - 1) {
            if (j < array.length - 1 - i) {
                comparisons++;
                if (array[j] > array[j + 1]) {
                    int tmp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = tmp;
                    swaps++;
                }
                j++;
            } else {
                j = 0;
                i++;
                if (i >= array.length - 1) {
                    sorted = true;
                    timer.stop();
                }
            }
        } else {
            sorted = true;
            timer.stop();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int pad = 25;
        int w = getWidth() - 2 * pad;
        int h = getHeight() - 75;
        double barW = (double) w / array.length;
        int sortedFrom = sorted ? 0 : array.length - i;

        for (int k = 0; k < array.length; k++) {
            int x = pad + (int) Math.round(k * barW);
            int bw = Math.max(4, (int) Math.round(barW) - 3);
            int bh = (int) Math.round((array[k] / 340.0) * h);
            int y = getHeight() - 25 - bh;

            if (k >= sortedFrom) {
                g2.setColor(new Color(46, 204, 113));
            } else if (!sorted && (k == j || k == j + 1)) {
                g2.setColor(new Color(231, 76, 60));
            } else {
                g2.setColor(new Color(74, 144, 226));
            }
            g2.fillRect(x, y, bw, bh);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        String status = sorted ? "Отсортировано!" : "Сортировка пузырьком...";
        g2.drawString(String.format("%s  |  Сравнений: %d  |  Обменов: %d", status, comparisons, swaps), 25, 28);
        g2.dispose();
    }
}
