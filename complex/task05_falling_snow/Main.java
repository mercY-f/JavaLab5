import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 05: Падающие снежинки");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            SnowfallPanel panel = new SnowfallPanel();
            JPanel controls = new JPanel();

            JButton pauseBtn = new JButton("Пауза");
            pauseBtn.addActionListener(e -> {
                boolean running = panel.toggleRunning();
                pauseBtn.setText(running ? "Пауза" : "Старт");
            });

            JSlider windSlider = new JSlider(-20, 20, 6);
            windSlider.addChangeListener(e -> panel.setWind(windSlider.getValue() / 10.0));

            controls.add(pauseBtn);
            controls.add(new JLabel("Ветер:"));
            controls.add(windSlider);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
