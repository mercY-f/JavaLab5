import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Task 08: Редактор графа");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            GraphPanel panel = new GraphPanel();
            JPanel controls = new JPanel();

            JComboBox<GraphPanel.Mode> modeBox = new JComboBox<>(GraphPanel.Mode.values());
            modeBox.addActionListener(e -> panel.setMode((GraphPanel.Mode) modeBox.getSelectedItem()));

            JCheckBox directedCheck = new JCheckBox("Ориентированный", false);
            directedCheck.addActionListener(e -> panel.setDirected(directedCheck.isSelected()));

            JButton sampleBtn = new JButton("Пример");
            sampleBtn.addActionListener(e -> panel.loadSampleGraph());

            JButton clearBtn = new JButton("Очистить");
            clearBtn.addActionListener(e -> panel.clear());

            controls.add(new JLabel("Режим:"));
            controls.add(modeBox);
            controls.add(directedCheck);
            controls.add(sampleBtn);
            controls.add(clearBtn);

            frame.add(controls, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
