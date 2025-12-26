import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String user = "root";  
        String password = "tiger";  

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                System.out.println("Connected to mydb successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! Make sure the JAR file is added.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Cannot connect to mydb!");
            e.printStackTrace();
        }
    }
}
