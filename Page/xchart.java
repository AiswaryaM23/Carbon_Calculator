package Page;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.statistics.DefaultStatisticalCategoryDataset;
import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class xchart extends JPanel {

    public xchart(String user) {
        String row1 = "Electricity";
        String row2 = "Transportation";
        String row3 = "Water";
        String row4 = "Food";

        try {
            // Create dataset
            DefaultStatisticalCategoryDataset dataset = new DefaultStatisticalCategoryDataset();
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Database connection
            try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "tiger");
                 Statement statement = connection.createStatement()) {

                ResultSet resultSet = statement.executeQuery("SELECT * FROM mydb." + user + " ORDER BY id DESC LIMIT 1");
                if (resultSet.next()) {
                    dataset.add(resultSet.getDouble("electricity"), 0, row1, "Latest");
                    dataset.add(resultSet.getDouble("transportation"), 0, row2, "Latest");
                    dataset.add(resultSet.getDouble("water"), 0, row3, "Latest");
                    dataset.add(resultSet.getDouble("food"), 0, row4, "Latest");
                } else {
                    System.out.println("No data is available");
                    dataset.add(0.0, 0, row1, "Latest");
                    dataset.add(0.0, 0, row2, "Latest");
                    dataset.add(0.0, 0, row3, "Latest");
                    dataset.add(0.0, 0, row4, "Latest");
                }

                ResultSet resultSet2 = statement.executeQuery("SELECT * FROM mydb."+user+" ORDER BY id DESC LIMIT 1 OFFSET 1");
                if (resultSet2.next()) {
                    dataset.add(resultSet2.getDouble("electricity"), 0, row1, "Second Latest");
                    dataset.add(resultSet2.getDouble("transportation"), 0, row2, "Second Latest");
                    dataset.add(resultSet2.getDouble("water"), 0, row3, "Second Latest");
                    dataset.add(resultSet2.getDouble("food"), 0, row4, "Second Latest");
                } else {
                    System.out.println("No data is available");
                    dataset.add(0.0, 0, row1, "Second Latest");
                    dataset.add(0.0, 0, row2, "Second Latest");
                    dataset.add(0.0, 0, row3, "Second Latest");
                    dataset.add(0.0, 0, row4, "Second Latest");
                }

                ResultSet resultSet3 = statement.executeQuery("SELECT * FROM mydb."+user+" ORDER BY id DESC LIMIT 1 OFFSET 2");
                if (resultSet3.next()) {
                    dataset.add(resultSet3.getDouble("electricity"), 0, row1, "Third Latest");
                    dataset.add(resultSet3.getDouble("transportation"), 0, row2, "Third Latest");
                    dataset.add(resultSet3.getDouble("water"), 0, row3, "Third Latest");
                    dataset.add(resultSet3.getDouble("food"), 0, row4, "Third Latest");
                } else {
                    System.out.println("No data is available");
                    dataset.add(0.0, 0, row1, "Third Latest");
                    dataset.add(0.0, 0, row2, "Third Latest");
                    dataset.add(0.0, 0, row3, "Third Latest");
                    dataset.add(0.0, 0, row4, "Third Latest");
                }

                ResultSet resultSet4 = statement.executeQuery("SELECT * FROM mydb."+user+" ORDER BY id DESC LIMIT 1 OFFSET 3");
                if (resultSet4.next()) {
                    dataset.add(resultSet4.getDouble("electricity"), 0, row1, "Fourth Latest");
                    dataset.add(resultSet4.getDouble("transportation"), 0, row2, "Fourth Latest");
                    dataset.add(resultSet4.getDouble("water"), 0, row3, "Fourth Latest");
                    dataset.add(resultSet4.getDouble("food"), 0, row4, "Fourth Latest");
                } else {
                    System.out.println("No data is available");
                    dataset.add(0.0, 0, row1, "Fourth Latest");
                    dataset.add(0.0, 0, row2, "Fourth Latest");
                    dataset.add(0.0, 0, row3, "Fourth Latest");
                    dataset.add(0.0, 0, row4, "Fourth Latest");
                }
            } catch (SQLException e) {
                System.err.println("SQL Exception: " + e.getMessage());
                e.printStackTrace();
            }

            // Create chart
            JFreeChart barChart = ChartFactory.createBarChart(
                    "Statistical Bar Chart", // Chart title
                    "Type", // X-Axis Label
                    "Value", // Y-Axis Label
                    dataset, // Dataset
                    PlotOrientation.VERTICAL,
                    true, // Include legend
                    true,
                    false
            );

            // Add chart to panel with a smaller size
            ChartPanel chartPanel = new ChartPanel(barChart);
            chartPanel.setPreferredSize(new java.awt.Dimension(560, 370));
            this.add(chartPanel);
        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String user = "a"; // Default user, replace with actual user if needed
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(user);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new xchart(user));
            frame.pack();
            frame.setVisible(true);
        });
    }
}
