import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        String[] labels = {"Java", "Python", "JavaScript", "C++", "Go"};
        double[] values = {32, 28, 18, 12, 10};

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 03: Круговая диаграмма");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new PieChartPanel(labels, values));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
