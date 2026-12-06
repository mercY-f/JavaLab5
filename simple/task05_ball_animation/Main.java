import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 05: Анимация движения шара");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            MovingBallPanel panel = new MovingBallPanel();
            JPanel controls = new JPanel();
            JButton toggleBtn = new JButton("Пауза");
            toggleBtn.addActionListener(e -> {
                boolean running = panel.toggleRunning();
                toggleBtn.setText(running ? "Пауза" : "Старт");
            });
            controls.add(toggleBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
