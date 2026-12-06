import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 09: Построение фрактала");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            FractalPanel panel = new FractalPanel();
            JPanel controls = new JPanel();

            JComboBox<FractalPanel.FractalType> typeBox = new JComboBox<>(FractalPanel.FractalType.values());
            JSpinner depthSpinner = new JSpinner(new SpinnerNumberModel(8, 0, 11, 1));

            typeBox.addActionListener(e -> {
                FractalPanel.FractalType selected = (FractalPanel.FractalType) typeBox.getSelectedItem();
                panel.setFractalType(selected);
                if (selected == FractalPanel.FractalType.KOCH && (Integer) depthSpinner.getValue() > 5) {
                    depthSpinner.setValue(4);
                }
            });
            depthSpinner.addChangeListener(e -> panel.setDepth((Integer) depthSpinner.getValue()));

            controls.add(new JLabel("Фрактал:"));
            controls.add(typeBox);
            controls.add(new JLabel("Глубина:"));
            controls.add(depthSpinner);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
