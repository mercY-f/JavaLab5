import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class BrushPanel extends JPanel {
    private BufferedImage canvas;
    private Color brushColor = new Color(30, 30, 30);
    private int brushSize = 6;
    private Point lastPoint;

    public BrushPanel() {
        setPreferredSize(new Dimension(700, 460));
        setBackground(Color.WHITE);
        initCanvas(700, 460);

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                lastPoint = e.getPoint();
                drawSegment(lastPoint, lastPoint);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point current = e.getPoint();
                if (lastPoint != null) {
                    drawSegment(lastPoint, current);
                }
                lastPoint = current;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                lastPoint = null;
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    private void initCanvas(int w, int h) {
        canvas = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = canvas.createGraphics();
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, w, h);
        g2.dispose();
    }

    private void ensureCanvasSize() {
        int w = Math.max(getWidth(), 1);
        int h = Math.max(getHeight(), 1);
        if (canvas == null || w > canvas.getWidth() || h > canvas.getHeight()) {
            int newW = Math.max(w, canvas == null ? 700 : canvas.getWidth());
            int newH = Math.max(h, canvas == null ? 460 : canvas.getHeight());
            BufferedImage next = new BufferedImage(newW, newH, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = next.createGraphics();
            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, newW, newH);
            if (canvas != null) {
                g2.drawImage(canvas, 0, 0, null);
            }
            g2.dispose();
            canvas = next;
        }
    }

    private void drawSegment(Point p1, Point p2) {
        ensureCanvasSize();
        Graphics2D g2 = canvas.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(brushColor);
        g2.setStroke(new BasicStroke(brushSize, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(p1.x, p1.y, p2.x, p2.y);
        g2.dispose();
        repaint();
    }

    public Color getBrushColor() {
        return brushColor;
    }

    public void setBrushColor(Color brushColor) {
        this.brushColor = brushColor;
    }

    public void setBrushSize(int brushSize) {
        this.brushSize = Math.max(1, brushSize);
    }

    public void clear() {
        initCanvas(Math.max(getWidth(), 700), Math.max(getHeight(), 460));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ensureCanvasSize();
        g.drawImage(canvas, 0, 0, null);
    }
}
