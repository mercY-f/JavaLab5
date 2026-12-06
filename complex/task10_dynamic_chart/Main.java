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
            JFrame frame = new JFrame("Complex Task 10: Динамический график");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            DynamicChartPanel panel = new DynamicChartPanel();
            JPanel controls = new JPanel();

            JButton toggleBtn = new JButton("Пауза");
            toggleBtn.addActionListener(e -> {
                boolean running = panel.toggleRunning();
                toggleBtn.setText(running ? "Пауза" : "Старт");
            });

            JSlider speedSlider = new JSlider(30, 400, 100);
            speedSlider.addChangeListener(e -> panel.setUpdateDelay(speedSlider.getValue()));

            controls.add(toggleBtn);
            controls.add(new JLabel("Интервал (мс):"));
            controls.add(speedSlider);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
