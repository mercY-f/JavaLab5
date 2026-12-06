import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 08: Рисование кистью");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            BrushPanel panel = new BrushPanel();
            JPanel controls = new JPanel();

            JButton colorBtn = new JButton("Цвет кисти...");
            colorBtn.addActionListener(e -> {
                Color chosen = JColorChooser.showDialog(frame, "Цвет кисти", panel.getBrushColor());
                if (chosen != null) {
                    panel.setBrushColor(chosen);
                }
            });

            JSlider sizeSlider = new JSlider(1, 30, 6);
            sizeSlider.addChangeListener(e -> panel.setBrushSize(sizeSlider.getValue()));

            JButton clearBtn = new JButton("Очистить");
            clearBtn.addActionListener(e -> panel.clear());

            controls.add(colorBtn);
            controls.add(new JLabel("Толщина:"));
            controls.add(sizeSlider);
            controls.add(clearBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
