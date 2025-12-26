import java.sql.*;
import javax.swing.*;

public class Login_user {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";  
        String dbPassword = "tiger";  
        String user = "jo";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
                System.out.println("Connected to mydb successfully!");

                // Search for the user using a prepared statement
                String searchQuery = "SELECT * FROM users WHERE Name = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(searchQuery);
                preparedStatement.setString(1, user);
                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    JOptionPane.showMessageDialog(null, "Successfully logged in");
                } else {
                    JOptionPane.showMessageDialog(null, "User not found. Please create an account.");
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
