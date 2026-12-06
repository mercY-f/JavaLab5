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
            JFrame frame = new JFrame("Complex Task 07: Визуализация сортировки пузырьком");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            BubbleSortPanel panel = new BubbleSortPanel();
            JPanel controls = new JPanel();

            JButton runBtn = new JButton("Старт / Пауза");
            runBtn.addActionListener(e -> panel.toggleRun());

            JButton stepBtn = new JButton("Шаг");
            stepBtn.addActionListener(e -> panel.stepSort());

            JButton shuffleBtn = new JButton("Перемешать");
            shuffleBtn.addActionListener(e -> panel.shuffle());

            JSlider delaySlider = new JSlider(5, 150, 45);
            delaySlider.addChangeListener(e -> panel.setDelayMs(delaySlider.getValue()));

            controls.add(runBtn);
            controls.add(stepBtn);
            controls.add(shuffleBtn);
            controls.add(new JLabel("Задержка (мс):"));
            controls.add(delaySlider);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
