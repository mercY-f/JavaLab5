import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class ImageResizePanel extends JPanel {
    private BufferedImage image;
    private int scalePercent = 100;

    public ImageResizePanel() {
        setPreferredSize(new Dimension(640, 440));
        setBackground(new Color(240, 242, 245));
        this.image = createSampleImage();
    }

    public static BufferedImage createSampleImage() {
        int w = 300;
        int h = 200;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setPaint(new GradientPaint(0, 0, new Color(40, 115, 220), w, h, new Color(100, 200, 170)));
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(255, 220, 80));
        g2.fillOval(30, 30, 60, 60);

        g2.setColor(new Color(255, 255, 255, 220));
        g2.setStroke(new BasicStroke(3f));
        g2.drawRoundRect(10, 10, w - 20, h - 20, 20, 20);

        g2.setFont(new Font("SansSerif", Font.BOLD, 22));
        g2.drawString("Java Image", 90, 112);
        g2.dispose();
        return img;
    }

    public void loadImage(File file) throws IOException {
        BufferedImage loaded = ImageIO.read(file);
        if (loaded == null) {
            throw new IOException("Неподдерживаемый формат изображения: " + file.getName());
        }
        this.image = loaded;
        repaint();
    }

    public int getScalePercent() {
        return scalePercent;
    }

    public void setScalePercent(int scalePercent) {
        this.scalePercent = Math.max(10, Math.min(250, scalePercent));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image == null) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        int drawW = Math.max(1, image.getWidth() * scalePercent / 100);
        int drawH = Math.max(1, image.getHeight() * scalePercent / 100);
        int x = (getWidth() - drawW) / 2;
        int y = (getHeight() - drawH) / 2;

        g2.drawImage(image, x, y, drawW, drawH, null);

        g2.setColor(Color.DARK_GRAY);
        g2.drawString(
            String.format("Масштаб: %d%% (%dx%d px)", scalePercent, drawW, drawH),
            12, 22
        );
        g2.dispose();
    }
}
