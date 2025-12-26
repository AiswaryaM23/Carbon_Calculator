package Page;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import javax.swing.*;
import java.awt.BasicStroke;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class liner_chart extends JPanel {

    public liner_chart(String user) {
        try {
            // Create dataset
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Database connection
            try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "tiger");
                 Statement statement = connection.createStatement()) {

                ResultSet resultSet = statement.executeQuery("SELECT totel FROM mydb."+user+" ORDER BY id DESC LIMIT 4");
                String[] labels = {"Latest", "Second", "Third", "Fourth"};
                int count = 0;
                while (resultSet.next()) {
                    dataset.addValue(resultSet.getDouble("totel"), "Total", labels[count]);
                    count++;
                }
                if (count == 0) {
                    System.out.println("No values");
                    dataset.addValue(0, "Total", labels[count]);
                }
            } catch (SQLException e) {
                System.err.println("SQL Exception: " + e.getMessage());
                e.printStackTrace();
            }

            // Create chart
            JFreeChart lineChart = ChartFactory.createLineChart(
                    "Line Chart ", // Chart title
                    "Time", // X-Axis Label
                    "Total", // Y-Axis Label
                    dataset, // Dataset
                    PlotOrientation.VERTICAL,
                    true, // Include legend
                    true,
                    false
            );

            // Make the chart lines thicker
            CategoryPlot plot = lineChart.getCategoryPlot();
            LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
            renderer.setSeriesStroke(0, new BasicStroke(3.0f)); // Set the thickness to 2.0f

            // Add chart to panel with preferred size
            ChartPanel chartPanel = new ChartPanel(lineChart);
            chartPanel.setPreferredSize(new java.awt.Dimension(400, 300)); // Set preferred size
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
            frame.add(new liner_chart(user));
            frame.pack();
            frame.setVisible(true);
        });
    }
}
