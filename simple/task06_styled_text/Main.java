import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 06: Текст со сменой шрифта и цвета");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            StyledTextPanel panel = new StyledTextPanel();
            JPanel controls = new JPanel();

            JTextField textField = new JTextField("Привет, Java Swing!", 14);
            textField.addActionListener(e -> panel.setTextContent(textField.getText()));

            JComboBox<String> fontBox = new JComboBox<>(new String[] {"SansSerif", "Serif", "Monospaced", "Dialog"});
            fontBox.addActionListener(e -> panel.setFontFamily((String) fontBox.getSelectedItem()));

            JSpinner sizeSpinner = new JSpinner(new SpinnerNumberModel(36, 12, 96, 2));
            sizeSpinner.addChangeListener(e -> panel.setFontSize((Integer) sizeSpinner.getValue()));

            JCheckBox boldCheck = new JCheckBox("Жирный", true);
            JCheckBox italicCheck = new JCheckBox("Курсив", false);
            Runnable updateStyle = () -> {
                int style = Font.PLAIN;
                if (boldCheck.isSelected()) style |= Font.BOLD;
                if (italicCheck.isSelected()) style |= Font.ITALIC;
                panel.setFontStyle(style);
            };
            boldCheck.addActionListener(e -> updateStyle.run());
            italicCheck.addActionListener(e -> updateStyle.run());

            JButton colorBtn = new JButton("Цвет...");
            colorBtn.addActionListener(e -> {
                Color chosen = JColorChooser.showDialog(frame, "Выберите цвет текста", panel.getTextColor());
                if (chosen != null) {
                    panel.setTextColor(chosen);
                }
            });

            JButton applyTextBtn = new JButton("Ок");
            applyTextBtn.addActionListener(e -> panel.setTextContent(textField.getText()));

            controls.add(new JLabel("Текст:"));
            controls.add(textField);
            controls.add(applyTextBtn);
            controls.add(fontBox);
            controls.add(sizeSpinner);
            controls.add(boldCheck);
            controls.add(italicCheck);
            controls.add(colorBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
