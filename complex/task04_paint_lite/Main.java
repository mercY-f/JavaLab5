import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 04: Paint Lite");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            PaintLitePanel panel = new PaintLitePanel();
            JPanel toolbar = new JPanel();

            JComboBox<PaintLitePanel.Tool> toolBox = new JComboBox<>(PaintLitePanel.Tool.values());
            toolBox.addActionListener(e -> panel.setTool((PaintLitePanel.Tool) toolBox.getSelectedItem()));

            JButton colorBtn = new JButton("Цвет...");
            colorBtn.addActionListener(e -> {
                Color c = JColorChooser.showDialog(frame, "Выбор цвета", panel.getColor());
                if (c != null) panel.setColor(c);
            });

            JSlider sizeSlider = new JSlider(1, 24, 4);
            sizeSlider.addChangeListener(e -> panel.setStrokeSize(sizeSlider.getValue()));

            JCheckBox fillCheck = new JCheckBox("Заливка", false);
            fillCheck.addActionListener(e -> panel.setFilled(fillCheck.isSelected()));

            JButton undoBtn = new JButton("Отменить");
            undoBtn.addActionListener(e -> panel.undo());

            JButton clearBtn = new JButton("Очистить");
            clearBtn.addActionListener(e -> panel.clear());

            toolbar.add(new JLabel("Инструмент:"));
            toolbar.add(toolBox);
            toolbar.add(colorBtn);
            toolbar.add(new JLabel("Толщина:"));
            toolbar.add(sizeSlider);
            toolbar.add(fillCheck);
            toolbar.add(undoBtn);
            toolbar.add(clearBtn);

            frame.add(toolbar, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
