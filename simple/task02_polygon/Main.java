import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 02: Многоугольник с n вершинами");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            PolygonPanel panel = new PolygonPanel();
            JPanel controls = new JPanel();
            JSpinner spinner = new JSpinner(new SpinnerNumberModel(panel.getSides(), 3, 30, 1));
            spinner.addChangeListener(e -> panel.setSides((Integer) spinner.getValue()));

            controls.add(new JLabel("Количество вершин (n):"));
            controls.add(spinner);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
