import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class SnakeGamePanel extends JPanel {
    private static final int COLS = 24;
    private static final int ROWS = 20;
    private static final int CELL = 24;

    private enum Dir { UP, DOWN, LEFT, RIGHT }

    private final LinkedList<Point> snake = new LinkedList<>();
    private final Random random = new Random();
    private Point food;
    private Dir direction = Dir.RIGHT;
    private Dir nextDirection = Dir.RIGHT;
    private boolean gameOver = false;
    private boolean paused = false;
    private int score = 0;
    private int highScore = 0;
    private final Timer timer;

    public SnakeGamePanel() {
        setPreferredSize(new Dimension(COLS * CELL, ROWS * CELL));
        setBackground(new Color(18, 22, 28));
        setFocusable(true);

        initGame();
        timer = new Timer(120, e -> tick());
        timer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if ((code == KeyEvent.VK_UP || code == KeyEvent.VK_W) && direction != Dir.DOWN) {
                    nextDirection = Dir.UP;
                } else if ((code == KeyEvent.VK_DOWN || code == KeyEvent.VK_S) && direction != Dir.UP) {
                    nextDirection = Dir.DOWN;
                } else if ((code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) && direction != Dir.RIGHT) {
                    nextDirection = Dir.LEFT;
                } else if ((code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) && direction != Dir.LEFT) {
                    nextDirection = Dir.RIGHT;
                } else if (code == KeyEvent.VK_SPACE || code == KeyEvent.VK_P) {
                    if (!gameOver) {
                        paused = !paused;
                        repaint();
                    }
                } else if (code == KeyEvent.VK_R || (gameOver && code == KeyEvent.VK_ENTER)) {
                    restart();
                }
            }
        });
    }

    public void initGame() {
        snake.clear();
        int startX = COLS / 2;
        int startY = ROWS / 2;
        snake.add(new Point(startX, startY));
        snake.add(new Point(startX - 1, startY));
        snake.add(new Point(startX - 2, startY));
        direction = Dir.RIGHT;
        nextDirection = Dir.RIGHT;
        score = 0;
        gameOver = false;
        paused = false;
        spawnFood();
    }

    public void restart() {
        initGame();
        timer.setDelay(120);
        timer.start();
        repaint();
    }

    private void spawnFood() {
        while (true) {
            Point candidate = new Point(random.nextInt(COLS), random.nextInt(ROWS));
            if (!snake.contains(candidate)) {
                food = candidate;
                return;
            }
        }
    }

    private void tick() {
        if (gameOver || paused) {
            return;
        }
        direction = nextDirection;
        Point head = snake.getFirst();
        Point next = new Point(head.x, head.y);
        switch (direction) {
            case UP: next.y--; break;
            case DOWN: next.y++; break;
            case LEFT: next.x--; break;
            case RIGHT: next.x++; break;
        }

        if (next.x < 0 || next.x >= COLS || next.y < 0 || next.y >= ROWS) {
            gameOver = true;
            repaint();
            return;
        }

        boolean eating = next.equals(food);
        Point tail = snake.getLast();
        for (Point segment : snake) {
            if (segment.equals(next) && (eating || !segment.equals(tail))) {
                gameOver = true;
                repaint();
                return;
            }
        }

        snake.addFirst(next);
        if (eating) {
            score += 10;
            if (score > highScore) highScore = score;
            spawnFood();
            int newDelay = Math.max(60, 120 - (score / 30) * 5);
            timer.setDelay(newDelay);
        } else {
            snake.removeLast();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Сетка
        g2.setColor(new Color(28, 34, 44));
        for (int c = 0; c <= COLS; c++) {
            g2.drawLine(c * CELL, 0, c * CELL, ROWS * CELL);
        }
        for (int r = 0; r <= ROWS; r++) {
            g2.drawLine(0, r * CELL, COLS * CELL, r * CELL);
        }

        // Яблоко
        if (food != null) {
            g2.setColor(new Color(239, 68, 68));
            g2.fillOval(food.x * CELL + 3, food.y * CELL + 3, CELL - 6, CELL - 6);
            g2.setColor(new Color(74, 222, 128));
            g2.fillRect(food.x * CELL + CELL / 2 - 1, food.y * CELL + 1, 3, 5);
        }

        // Змейка
        for (int i = 0; i < snake.size(); i++) {
            Point p = snake.get(i);
            g2.setColor(i == 0 ? new Color(34, 197, 94) : new Color(22, 163, 74));
            g2.fillRoundRect(p.x * CELL + 2, p.y * CELL + 2, CELL - 4, CELL - 4, 8, 8);
        }

        // Счёт
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.drawString("Счёт: " + score + "   Рекорд: " + highScore, 10, 20);

        if (paused || gameOver) {
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 28));
            String title = gameOver ? "ИГРА ОКОНЧЕНА" : "ПАУЗА";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(title, (getWidth() - fm.stringWidth(title)) / 2, getHeight() / 2 - 10);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
            String hint = gameOver ? "Нажмите R или Enter для перезапуска" : "Нажмите Пробел для продолжения";
            FontMetrics fm2 = g2.getFontMetrics();
            g2.drawString(hint, (getWidth() - fm2.stringWidth(hint)) / 2, getHeight() / 2 + 24);
        }

        g2.dispose();
    }
}
