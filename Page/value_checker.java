package Page;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.*;
public class value_checker {
    public void main(String user) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";
        String dbPassword = "tiger";
        
        try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
            System.out.println("Connected to mydb successfully!");
            
            String query = "SELECT * FROM mydb."+user+" ORDER BY id DESC LIMIT 1";
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {
                
                if (resultSet.next()) {
                    int electricity = resultSet.getInt("electricity");
                    int transportation = resultSet.getInt("transportation");
                    int water = resultSet.getInt("water");
                    int food = resultSet.getInt("food");
                    int total = resultSet.getInt("totel");
                    
                    System.out.println("Latest Values:");
                    System.out.println("Electricity: " + electricity);
                    System.out.println("Transportation: " + transportation);
                    System.out.println("Water: " + water);
                    System.out.println("Food: " + food);
                    System.out.println("Total: " + total);
                    if (electricity > 3.29) {
                        JOptionPane.showMessageDialog(null, "The electricity usage is higher than average!", "Warning", JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "The electricity usage is normal.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                    if (transportation > 30) {
                        JOptionPane.showMessageDialog(null, "The transportation usage is higher than average!", "Warning", JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "The transportation usage is normal.", "Info", JOptionPane.INFORMATION_MESSAGE);
                        System.out.println("The transportation usage is normal.");
                    }
                    if (water > 4.86) {
                        JOptionPane.showMessageDialog(null, "The water usage is higher than average!", "Warning", JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "The water usage is normal.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                    if (food > 4.86) {
                        JOptionPane.showMessageDialog(null, "The food usage is higher than average!", "Warning", JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "The food usage is normal.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                    
                } else {
                    System.out.println("No data found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error while connecting to the database or fetching data.");
            e.printStackTrace();
        }

    }
}
