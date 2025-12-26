import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class New_user {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";  
        String dbPassword = "tiger";  
        String user = args[0];
        String password = args[1];
        String email = args[2];

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
                System.out.println("Connected to mydb successfully!");
                // Create a statement
                try (Statement statement = connection.createStatement()) {
                    // Check if the user already exists
                    String checkQuery = "SELECT * FROM users WHERE Name = '" + user + "' AND Email = '" + email + "'";
                    try (ResultSet resultSet = statement.executeQuery(checkQuery)) {
                        if (resultSet.next()) {
                            System.out.println("Account is already created!");
                        } else {
                            // Check if the email is already registered
                            String emailCheckQuery = "SELECT * FROM users WHERE Email = '" + email + "'";
                            try (ResultSet emailResultSet = statement.executeQuery(emailCheckQuery)) {
                                if (emailResultSet.next()) {
                                    System.out.println("Email is already registered!");
                                } else {
                                    // Insert a new user
                                    String insertQuery = "INSERT INTO users (Name, Email, password) VALUES ('" + user + "', '" + email + "', '" + password + "')";
                                    int rowsAffected = statement.executeUpdate(insertQuery);

                                    if (rowsAffected > 0) {
                                        System.out.println("A new user was inserted successfully!");
                                    }
                                }
                            }
                        }
                    }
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
