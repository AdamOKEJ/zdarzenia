import javax.swing.*;
import java.awt.*;

public class ClickCounter extends JFrame {
    private JLabel countLabel;
    private int clickCount = 0;

    public ClickCounter() {
        setTitle("Licznik Kliknięć");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);

        JButton clickButton = new JButton("Kliknij mnie!");
        countLabel = new JLabel("Liczba kliknięć: 0", SwingConstants.CENTER);

        setLayout(new BorderLayout());
        add(clickButton, BorderLayout.CENTER);
        add(countLabel, BorderLayout.SOUTH);

        clickButton.addActionListener(e -> {
            clickCount++;
            countLabel.setText("Liczba kliknięć: " + clickCount);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ClickCounter().setVisible(true);
        });
    }
}