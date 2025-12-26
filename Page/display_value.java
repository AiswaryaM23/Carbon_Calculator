package Page;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class display_value {
    public String main(String users) {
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
                
                // Retrieve and display the values from the 'totel' column
                String selectTotelQuery = "SELECT totel FROM "+users+" ORDER BY id DESC LIMIT 2";
                ResultSet totelResultSet = statement.executeQuery(selectTotelQuery);
                float firstTotel = 0;
                float secondTotel = 0;
                int count = 0;
                while (totelResultSet.next()) {
                    if (count == 0) {
                        firstTotel = totelResultSet.getFloat("totel");
                    } else if (count == 1) {
                        secondTotel = totelResultSet.getFloat("totel");
                    }
                    count++;
                }
                if (count < 2) {
                    return "No data found";
                }
                if (firstTotel > secondTotel) {
                    if(firstTotel == 100){
                        
                    }
                    return "<html>Total carbon emission:\n" + firstTotel + " kg/CO2e<br><br>Compared to previous data,<br>the carbon emissions have increased</html>";
                } else {
                    return "<html>Total carbon emission:\n" + firstTotel + " kg/CO2e<br><br>Compared to previous data,<br>the carbon emissions have decreased</html>";

                }

            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! Make sure the JAR file is added.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Cannot connect to mydb!");
            e.printStackTrace();
        }
        return "An error occurred";
    }
}
