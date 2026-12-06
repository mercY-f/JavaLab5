import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Special Task: Игра Змейка");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.setLayout(new BorderLayout());

            SnakeGamePanel gamePanel = new SnakeGamePanel();
            JLabel hintLabel = new JLabel("Управление: Стрелки / WASD | Пауза: Пробел | Заново: R", SwingConstants.CENTER);

            frame.add(gamePanel, BorderLayout.CENTER);
            frame.add(hintLabel, BorderLayout.SOUTH);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            gamePanel.requestFocusInWindow();
        });
    }
}
