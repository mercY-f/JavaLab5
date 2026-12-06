import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 02: График функции");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            FunctionPlotPanel panel = new FunctionPlotPanel();
            JPanel controls = new JPanel();
            JComboBox<FunctionPlotPanel.FunctionType> combo = new JComboBox<>(FunctionPlotPanel.FunctionType.values());
            combo.addActionListener(e -> panel.setFunction((FunctionPlotPanel.FunctionType) combo.getSelectedItem()));

            controls.add(new JLabel("Функция:"));
            controls.add(combo);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
