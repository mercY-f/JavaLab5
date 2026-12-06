import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class GraphPanel extends JPanel {
    public enum Mode {
        ADD_VERTEX("Добавить вершину"),
        ADD_EDGE("Соединить рёбром"),
        MOVE("Переместить");

        final String title;
        Mode(String title) {
            this.title = title;
        }
        @Override
        public String toString() {
            return title;
        }
    }

    private static class Vertex {
        int x, y;
        final String label;
        Vertex(int x, int y, String label) {
            this.x = x;
            this.y = y;
            this.label = label;
        }
    }

    private static class Edge {
        final Vertex from;
        final Vertex to;
        Edge(Vertex from, Vertex to) {
            this.from = from;
            this.to = to;
        }
    }

    private static final int RADIUS = 20;
    private final List<Vertex> vertices = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();
    private Mode mode = Mode.ADD_VERTEX;
    private boolean directed = false;
    private Vertex selectedVertex = null;
    private Vertex draggedVertex = null;

    public GraphPanel() {
        setPreferredSize(new Dimension(760, 480));
        setBackground(Color.WHITE);
        loadSampleGraph();

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Vertex hit = findVertex(e.getPoint());
                if (mode == Mode.ADD_VERTEX) {
                    if (hit == null) {
                        vertices.add(new Vertex(e.getX(), e.getY(), String.valueOf(vertices.size() + 1)));
                        repaint();
                    }
                } else if (mode == Mode.ADD_EDGE) {
                    if (hit != null) {
                        if (selectedVertex == null) {
                            selectedVertex = hit;
                        } else if (selectedVertex != hit) {
                            addEdgeUnique(selectedVertex, hit);
                            selectedVertex = null;
                        } else {
                            selectedVertex = null;
                        }
                        repaint();
                    }
                } else if (mode == Mode.MOVE) {
                    draggedVertex = hit;
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (mode == Mode.MOVE && draggedVertex != null) {
                    draggedVertex.x = e.getX();
                    draggedVertex.y = e.getY();
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                draggedVertex = null;
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    public void loadSampleGraph() {
        vertices.clear();
        edges.clear();
        selectedVertex = null;
        Vertex v1 = new Vertex(180, 140, "1");
        Vertex v2 = new Vertex(380, 90, "2");
        Vertex v3 = new Vertex(560, 180, "3");
        Vertex v4 = new Vertex(460, 340, "4");
        Vertex v5 = new Vertex(220, 320, "5");
        vertices.add(v1);
        vertices.add(v2);
        vertices.add(v3);
        vertices.add(v4);
        vertices.add(v5);
        edges.add(new Edge(v1, v2));
        edges.add(new Edge(v2, v3));
        edges.add(new Edge(v3, v4));
        edges.add(new Edge(v4, v5));
        edges.add(new Edge(v5, v1));
        edges.add(new Edge(v2, v4));
        repaint();
    }

    public void clear() {
        vertices.clear();
        edges.clear();
        selectedVertex = null;
        repaint();
    }

    public void setMode(Mode mode) {
        this.mode = mode;
        this.selectedVertex = null;
        repaint();
    }

    public void setDirected(boolean directed) {
        this.directed = directed;
        repaint();
    }

    private Vertex findVertex(Point p) {
        for (int i = vertices.size() - 1; i >= 0; i--) {
            Vertex v = vertices.get(i);
            if (Point.distance(v.x, v.y, p.x, p.y) <= RADIUS) {
                return v;
            }
        }
        return null;
    }

    private void addEdgeUnique(Vertex a, Vertex b) {
        for (Edge e : edges) {
            if (e.from == a && e.to == b) return;
            if (!directed && e.from == b && e.to == a) return;
        }
        edges.add(new Edge(a, b));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setStroke(new BasicStroke(2.2f));
        for (Edge e : edges) {
            g2.setColor(new Color(90, 100, 115));
            g2.drawLine(e.from.x, e.from.y, e.to.x, e.to.y);
            if (directed) {
                drawArrowHead(g2, e.from.x, e.from.y, e.to.x, e.to.y);
            }
        }

        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        FontMetrics fm = g2.getFontMetrics();
        for (Vertex v : vertices) {
            boolean selected = (v == selectedVertex);
            g2.setColor(selected ? new Color(251, 188, 5) : new Color(66, 133, 244));
            g2.fillOval(v.x - RADIUS, v.y - RADIUS, RADIUS * 2, RADIUS * 2);
            g2.setColor(new Color(25, 65, 145));
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(v.x - RADIUS, v.y - RADIUS, RADIUS * 2, RADIUS * 2);

            g2.setColor(Color.WHITE);
            int lw = fm.stringWidth(v.label);
            g2.drawString(v.label, v.x - lw / 2, v.y + fm.getAscent() / 2 - 2);
        }

        g2.setColor(new Color(80, 85, 95));
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2.drawString("Вершин: " + vertices.size() + " | Рёбер: " + edges.size(), 14, getHeight() - 12);
        g2.dispose();
    }

    private void drawArrowHead(Graphics2D g2, int x1, int y1, int x2, int y2) {
        double angle = Math.atan2(y2 - y1, x2 - x1);
        int ax = (int) Math.round(x2 - RADIUS * Math.cos(angle));
        int ay = (int) Math.round(y2 - RADIUS * Math.sin(angle));
        int len = 12;
        double a1 = angle - Math.PI / 7.0;
        double a2 = angle + Math.PI / 7.0;
        g2.drawLine(ax, ay, (int) Math.round(ax - len * Math.cos(a1)), (int) Math.round(ay - len * Math.sin(a1)));
        g2.drawLine(ax, ay, (int) Math.round(ax - len * Math.cos(a2)), (int) Math.round(ay - len * Math.sin(a2)));
    }
}
