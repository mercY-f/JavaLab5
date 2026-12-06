import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ButtonsFrame extends JFrame {
    private int clickCount = 0;
    private int colorIndex = 0;
    private final Color[] palette = {
        new Color(245, 247, 250),
        new Color(225, 240, 255),
        new Color(230, 250, 235),
        new Color(255, 242, 225)
    };

    public ButtonsFrame() {
        super("Simple Task 09: Окно с кнопками и обработкой кликов");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        setPreferredSize(new Dimension(520, 260));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(palette[0]);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel statusLabel = new JLabel("Нажмите любую кнопку ниже (кликов: 0)", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        centerPanel.add(statusLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));

        JButton countBtn = new JButton("Счётчик +1");
        countBtn.addActionListener(e -> {
            clickCount++;
            statusLabel.setText("Кнопка нажата! Всего кликов: " + clickCount);
        });

        JButton colorBtn = new JButton("Сменить фон");
        colorBtn.addActionListener(e -> {
            colorIndex = (colorIndex + 1) % palette.length;
            centerPanel.setBackground(palette[colorIndex]);
            statusLabel.setText("Фон обновлён (вариант #" + (colorIndex + 1) + ")");
        });

        JButton greetBtn = new JButton("Сообщение");
        greetBtn.addActionListener(e -> {
            statusLabel.setText("Показано диалоговое окно");
            JOptionPane.showMessageDialog(this, "Привет! Обработка клика сработала.", "Информация", JOptionPane.INFORMATION_MESSAGE);
        });

        JButton resetBtn = new JButton("Сброс");
        resetBtn.addActionListener(e -> {
            clickCount = 0;
            colorIndex = 0;
            centerPanel.setBackground(palette[0]);
            statusLabel.setText("Состояние сброшено (кликов: 0)");
        });

        buttonPanel.add(countBtn);
        buttonPanel.add(colorBtn);
        buttonPanel.add(greetBtn);
        buttonPanel.add(resetBtn);

        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }
}
