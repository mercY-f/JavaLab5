import java.awt.BorderLayout;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        File sampleFile = new File("sample.png");
        if (!sampleFile.exists()) {
            try {
                ImageIO.write(ImageResizePanel.createSampleImage(), "png", sampleFile);
            } catch (IOException ignored) {
            }
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 03: Изображение и изменение размера");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            ImageResizePanel panel = new ImageResizePanel();
            if (sampleFile.exists()) {
                try {
                    panel.loadImage(sampleFile);
                } catch (IOException ignored) {
                }
            }

            JPanel controls = new JPanel();
            JSlider slider = new JSlider(20, 200, 100);
            slider.setMajorTickSpacing(45);
            slider.setPaintTicks(true);
            slider.setPaintLabels(true);
            slider.addChangeListener(e -> panel.setScalePercent(slider.getValue()));

            JButton openButton = new JButton("Открыть файл...");
            openButton.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser(".");
                if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    try {
                        panel.loadImage(chooser.getSelectedFile());
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            JButton resetButton = new JButton("100%");
            resetButton.addActionListener(e -> slider.setValue(100));

            controls.add(openButton);
            controls.add(new JLabel("Масштаб (%):"));
            controls.add(slider);
            controls.add(resetButton);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
