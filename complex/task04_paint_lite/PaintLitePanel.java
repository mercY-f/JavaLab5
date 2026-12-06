import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.Deque;
import javax.swing.JPanel;

public class PaintLitePanel extends JPanel {
    public enum Tool {
        BRUSH("Кисть"),
        LINE("Линия"),
        RECT("Прямоугольник"),
        OVAL("Овал"),
        TRIANGLE("Треугольник"),
        ERASER("Ластик");

        final String title;
        Tool(String title) {
            this.title = title;
        }
        @Override
        public String toString() {
            return title;
        }
    }

    private BufferedImage canvas;
    private final Deque<BufferedImage> history = new ArrayDeque<>();
    private Tool tool = Tool.BRUSH;
    private Color color = new Color(30, 90, 200);
    private int strokeSize = 4;
    private boolean filled = false;
    private Point startPoint;
    private Point currentPoint;

    public PaintLitePanel() {
        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);
        initCanvas(800, 500);

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                saveSnapshot();
                startPoint = e.getPoint();
                currentPoint = e.getPoint();
                if (tool == Tool.BRUSH || tool == Tool.ERASER) {
                    drawFreehand(startPoint, startPoint);
                }
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point next = e.getPoint();
                if (tool == Tool.BRUSH || tool == Tool.ERASER) {
                    drawFreehand(currentPoint, next);
                }
                currentPoint = next;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                currentPoint = e.getPoint();
                if (tool != Tool.BRUSH && tool != Tool.ERASER && startPoint != null) {
                    Graphics2D g2 = canvas.createGraphics();
                    drawShape(g2, startPoint, currentPoint);
                    g2.dispose();
                }
                startPoint = null;
                currentPoint = null;
                repaint();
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

    private void saveSnapshot() {
        if (history.size() >= 20) {
            history.removeLast();
        }
        BufferedImage copy = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = copy.createGraphics();
        g2.drawImage(canvas, 0, 0, null);
        g2.dispose();
        history.push(copy);
    }

    public void undo() {
        if (!history.isEmpty()) {
            canvas = history.pop();
            repaint();
        }
    }

    public void clear() {
        saveSnapshot();
        initCanvas(canvas.getWidth(), canvas.getHeight());
        repaint();
    }

    public void setTool(Tool tool) {
        this.tool = tool;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setStrokeSize(int strokeSize) {
        this.strokeSize = Math.max(1, strokeSize);
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    private void drawFreehand(Point p1, Point p2) {
        Graphics2D g2 = canvas.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(tool == Tool.ERASER ? Color.WHITE : color);
        int size = tool == Tool.ERASER ? strokeSize * 2 : strokeSize;
        g2.setStroke(new BasicStroke(size, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(p1.x, p1.y, p2.x, p2.y);
        g2.dispose();
    }

    private void drawShape(Graphics2D g2, Point p1, Point p2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(strokeSize, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int x = Math.min(p1.x, p2.x);
        int y = Math.min(p1.y, p2.y);
        int w = Math.abs(p2.x - p1.x);
        int h = Math.abs(p2.y - p1.y);

        switch (tool) {
            case LINE:
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
                break;
            case RECT:
                if (filled) g2.fillRect(x, y, w, h);
                else g2.drawRect(x, y, w, h);
                break;
            case OVAL:
                if (filled) g2.fillOval(x, y, w, h);
                else g2.drawOval(x, y, w, h);
                break;
            case TRIANGLE:
                Polygon poly = new Polygon(
                    new int[] {x + w / 2, x, x + w},
                    new int[] {y, y + h, y + h},
                    3
                );
                if (filled) g2.fillPolygon(poly);
                else g2.drawPolygon(poly);
                break;
            default:
                break;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(canvas, 0, 0, null);
        if (startPoint != null && currentPoint != null && tool != Tool.BRUSH && tool != Tool.ERASER) {
            Graphics2D g2 = (Graphics2D) g.create();
            drawShape(g2, startPoint, currentPoint);
            g2.dispose();
        }
    }
}
