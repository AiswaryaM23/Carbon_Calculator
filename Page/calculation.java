package Page;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class calculation {
    public void main(String users) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String user = "root";  
        String password = "tiger";  

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                System.out.println("Connected to mydb successfully!");

                // Create a statement
                Statement statement = connection.createStatement();

                // Execute a query to get the last data entries from 'electricity', 'transportation', 'water', and 'food' columns of table 'ajith'
                String query = "SELECT id, electricity, transportation, water, food FROM "+users+" ORDER BY id DESC LIMIT 1";
                ResultSet resultSet = statement.executeQuery(query);
                float totel = 0;
                int id = 0;

                // Process the result set
                if (resultSet.next()) {
                    id = resultSet.getInt("id");
                    int electricity = resultSet.getInt("electricity");
                    int transportation = resultSet.getInt("transportation");
                    int water = resultSet.getInt("water");
                    int food = resultSet.getInt("food");
                    float rE = electricity * (0.5f);
                    float tE = transportation * 0.2f;
                    float wE = water * 0.0004f;
                    float fE = food * 2.5f;
                    totel = rE + tE + wE + fE;
                }

                // Update the 'totel' column
                String updateQuery = "UPDATE ajith SET totel = " + totel + " WHERE id = " + id;
                statement.executeUpdate(updateQuery);
                System.out.println("Updated totel column successfully!");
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
