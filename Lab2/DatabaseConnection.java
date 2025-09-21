package Lab2;

public class DatabaseConnection {
    private static volatile DatabaseConnection instance;
    private boolean isConnected;

    private DatabaseConnection() {
        // private constructor to prevent instantiation
    }
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {        
                    instance = new DatabaseConnection(); // returns the same instance
                }
            }
        }
        // instance = new DatabaseConnection(); // creates new instance every time
        return instance;
    }
    public void connect() {
        // logic to establish a database connection
        isConnected = true;
    }
    public void disconnect() {
        // logic to disconnect from the database
        isConnected = false;
    }

    public static void main(String[] args) {
        DatabaseConnection dbConnection1 = DatabaseConnection.getInstance();
        DatabaseConnection dbConnection2 = DatabaseConnection.getInstance();

        // System.out.println("Are both dbConnection instances the same? " + (dbConnection1 == dbConnection2));
        // Task 2: Test if both are the same instance
        System.out.println("Are both dbConnection instances the same? " + (dbConnection1 == dbConnection2));

        // Task 3: Test connecting and disconnecting
        dbConnection1.connect();
        System.out.println("Is dbConnection1 connected? " + dbConnection1.isConnected);

        dbConnection2.disconnect(); // should affect the same instance
        System.out.println("Is dbConnection2 connected? " + dbConnection2.isConnected);
    }
}
