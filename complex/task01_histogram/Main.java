import java.awt.BorderLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 01: Гистограмма по массиву");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            HistogramPanel panel = new HistogramPanel();
            JPanel controls = new JPanel();
            JTextField inputField = new JTextField("18, 42, 27, 65, 51, 34, 78, 45, 29, 60", 26);
            JButton applyBtn = new JButton("Построить");
            JButton randomBtn = new JButton("Случайный массив");

            applyBtn.addActionListener(e -> {
                try {
                    String[] parts = inputField.getText().split(",");
                    int[] arr = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        arr[i] = Integer.parseInt(parts[i].trim());
                    }
                    panel.setData(arr);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Введите целые числа через запятую.", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            });

            Random rnd = new Random();
            randomBtn.addActionListener(e -> {
                int[] arr = new int[10];
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < arr.length; i++) {
                    arr[i] = 10 + rnd.nextInt(90);
                    if (i > 0) sb.append(", ");
                    sb.append(arr[i]);
                }
                inputField.setText(sb.toString());
                panel.setData(arr);
            });

            controls.add(new JLabel("Массив:"));
            controls.add(inputField);
            controls.add(applyBtn);
            controls.add(randomBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
