import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class StyledTextPanel extends JPanel {
    private String text = "Привет, Java Swing!";
    private String fontFamily = "SansSerif";
    private int fontSize = 36;
    private int fontStyle = Font.BOLD;
    private Color textColor = new Color(35, 95, 200);

    public StyledTextPanel() {
        setPreferredSize(new Dimension(640, 340));
        setBackground(Color.WHITE);
    }

    public void setTextContent(String text) {
        this.text = (text == null || text.isEmpty()) ? "Пусто" : text;
        repaint();
    }

    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
        repaint();
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
        repaint();
    }

    public void setFontStyle(int fontStyle) {
        this.fontStyle = fontStyle;
        repaint();
    }

    public Color getTextColor() {
        return textColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        Font font = new Font(fontFamily, fontStyle, fontSize);
        g2.setFont(font);
        g2.setColor(textColor);

        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(text, x, y);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2.setColor(Color.GRAY);
        g2.drawString(String.format("Шрифт: %s, %d pt", fontFamily, fontSize), 12, getHeight() - 12);
        g2.dispose();
    }
}
