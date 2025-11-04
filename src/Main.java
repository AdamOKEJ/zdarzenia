public class Main {
    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            ClickCounter clickCounter = new ClickCounter();
            EventLoggerApp eventLoggerApp = new EventLoggerApp();

            
            clickCounter.setVisible(true);
            eventLoggerApp.setVisible(true);



        });
    }
}
