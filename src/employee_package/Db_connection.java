package employee_package;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Db_connection {

	private static String url = "jdbc:mysql://localhost:3306/";
	private static String username = "root";
    private static String DB_NAME = "employee_db";
	private static String password = "gaurav@12";

	static {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 1: Connect to MySQL (no DB selected yet)
            try (Connection conn = DriverManager.getConnection(url, username, password);
                 Statement stmt = conn.createStatement()) {

                // Step 2: Create database if not exists
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
                System.out.println("Database checked/created: " + DB_NAME);

                // Step 3: Create table if not exists
                String createTableSQL = "CREATE TABLE IF NOT EXISTS " + DB_NAME + ".Employee ("
                        + "id INT PRIMARY KEY, "
                        + "name VARCHAR(100) NOT NULL, "
                        + "salary DOUBLE)";
                stmt.executeUpdate(createTableSQL);
                System.out.println("Table checked/created: Employee");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // This method returns connection to your employee_db
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url + DB_NAME, username, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
	
	
}
