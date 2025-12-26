package Page;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class xchart2 extends JPanel {

    public xchart2(String user) {
        try {
            // Create dataset
            DefaultPieDataset dataset = new DefaultPieDataset();
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Database connection
            try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "tiger");
                 Statement statement = connection.createStatement()) {

                ResultSet resultSet = statement.executeQuery("SELECT totel FROM mydb."+user+" ORDER BY id DESC LIMIT 4");
                String[] labels = {"Latest", "Second Latest", "Third Latest", "Fourth Latest"};
                int count = 0;
                while (resultSet.next()) {
                    dataset.setValue(labels[count], resultSet.getDouble("totel"));
                    count++;
                }
                if (count == 0) {
                    System.out.println("No values");
                    dataset.setValue(labels[count], 0.0);
                }
            } catch (SQLException e) {
                System.err.println("SQL Exception: " + e.getMessage());
                e.printStackTrace();
            }

            // Create chart
            JFreeChart pieChart = ChartFactory.createPieChart(
                    "Pie Chart ", // Chart title
                    dataset, // Dataset
                    true, // Include legend
                    true,
                    false
            );

            // Customize the chart
            PiePlot plot = (PiePlot) pieChart.getPlot();
            plot.setSectionPaint("Latest", new java.awt.Color(221, 162, 104));
            plot.setSectionPaint("Second Latest", new java.awt.Color(245, 224, 157));
            plot.setSectionPaint("Third Latest", new java.awt.Color(240, 128, 128));
            plot.setSectionPaint("Fourth Latest", new java.awt.Color(63, 79, 102));

            // Add chart to panel with preferred size
            ChartPanel chartPanel = new ChartPanel(pieChart);
            chartPanel.setPreferredSize(new java.awt.Dimension(430, 320)); // Set preferred size
            this.add(chartPanel);
        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String user) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(user);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new xchart2(user));
            frame.pack();
            frame.setVisible(true);
        });
    }
}
