import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class EventLoggerApp extends JFrame {
    private JTextArea logArea;
    private JButton clearButton;
    private Map<Character, Integer> keyCountMap;

    public EventLoggerApp() {
        setTitle("Aplikacja Diagnostyczna Zdarzeń");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        keyCountMap = new HashMap<>();
        initializeComponents();
        setupEventListeners();
    }

    private void initializeComponents() {

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        clearButton = new JButton("Wyczyść logi");


        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(clearButton, BorderLayout.SOUTH);
    }

    private void setupEventListeners() {

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
                keyCountMap.clear();
                logEvent("Logi wyczyszczone");
            }
        });


        logArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                logEvent("MYSZ: Kliknięcie w: [" + e.getX() + "], [" + e.getY() + "]");
            }
        });


        logArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char keyChar = e.getKeyChar();


                keyCountMap.put(keyChar, keyCountMap.getOrDefault(keyChar, 0) + 1);
                int count = keyCountMap.get(keyChar);

                logEvent("KLAWISZ: Wpisano: '" + keyChar + "' - łącznie: " + count + " razy");
            }
        });


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int option = JOptionPane.showConfirmDialog(
                        EventLoggerApp.this,
                        "Czy na pewno chcesz zamknąć aplikację?",
                        "Potwierdzenie zamknięcia",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    private void logEvent(String message) {
        SwingUtilities.invokeLater(() -> {
            logArea.append("[" + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")) + "] " + message + "\n");


            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EventLoggerApp().setVisible(true);
        });
    }
}