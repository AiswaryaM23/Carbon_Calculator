package Page;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.time.LocalDate;  // Import LocalDate class

public class User_db {
    public void main(String user) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";  
        String dbPassword = "tiger";  
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
                System.out.println("Connected to mydb successfully!");

                String createTableSQL = "CREATE TABLE " + user + " ("
                        + "id INT(11) NOT NULL AUTO_INCREMENT, "
                        + "electricity INT, "
                        + "transportation INT, "
                        + "water INT, "
                        + "food INT, "
                        + "totel INT, "
                        + "PRIMARY KEY (id))";

                try (Statement statement = connection.createStatement()) {
                    statement.execute(createTableSQL);
                    System.out.println("Table '" + user + "' created successfully!");
                }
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

