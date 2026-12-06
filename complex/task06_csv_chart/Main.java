import java.awt.BorderLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    private static void ensureSampleCsv(File file) {
        if (file.exists()) return;
        String sample = String.join(System.lineSeparator(),
            "Месяц,Доход,Расход",
            "Янв,120,85",
            "Фев,135,90",
            "Мар,150,95",
            "Апр,165,110",
            "Май,190,120",
            "Июн,210,130"
        );
        try (Writer w = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            w.write(sample);
        } catch (IOException ignored) {
        }
    }

    public static void main(String[] args) {
        File defaultCsv = new File("data.csv");
        ensureSampleCsv(defaultCsv);

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 06: График из CSV");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            CsvChartPanel panel = new CsvChartPanel();
            try {
                panel.loadCsv(defaultCsv);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Ошибка CSV", JOptionPane.ERROR_MESSAGE);
            }

            JPanel controls = new JPanel();
            JButton openBtn = new JButton("Выбрать CSV...");
            openBtn.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser(".");
                if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    try {
                        panel.loadCsv(chooser.getSelectedFile());
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Ошибка чтения CSV", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            controls.add(openBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
