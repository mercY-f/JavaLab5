import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 04: Градиентный фон");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            GradientPanel panel = new GradientPanel();
            JPanel controls = new JPanel();

            JButton sunsetBtn = new JButton("Закат");
            sunsetBtn.addActionListener(e -> panel.setColors(new Color(255, 94, 98), new Color(255, 195, 113)));

            JButton oceanBtn = new JButton("Океан");
            oceanBtn.addActionListener(e -> panel.setColors(new Color(33, 147, 176), new Color(109, 213, 237)));

            JButton forestBtn = new JButton("Лес");
            forestBtn.addActionListener(e -> panel.setColors(new Color(17, 153, 142), new Color(56, 239, 125)));

            JCheckBox diagonalCheck = new JCheckBox("Диагональный", true);
            diagonalCheck.addActionListener(e -> panel.setDiagonal(diagonalCheck.isSelected()));

            controls.add(sunsetBtn);
            controls.add(oceanBtn);
            controls.add(forestBtn);
            controls.add(diagonalCheck);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
