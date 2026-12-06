import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        String[] days = {"Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс"};
        double[] activity = {24, 38, 31, 52, 47, 68, 61};

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Task 10: Простая линейная диаграмма");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new SimpleLineChartPanel(days, activity));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
