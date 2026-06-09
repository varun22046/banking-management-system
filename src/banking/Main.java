package banking;

public class Main {
    public static void main(String[] args) {
        // Load MySQL JDBC Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Add mysql-connector-java.jar to classpath.");
            e.printStackTrace();
            return;
        }

        // Launch the login window on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
