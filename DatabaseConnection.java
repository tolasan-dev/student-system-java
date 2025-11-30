package Studentsystem.com;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    private static final String USER = "root"; // replace with your MySQL username
    private static final String PASSWORD = "password"; // replace with your MySQL password

    public static Connection getConnection() {
        try {
            // Load the MySQL driver (optional for newer versions of JDBC)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println("Error connecting to the database.");
            return null;
        }
    }
}
