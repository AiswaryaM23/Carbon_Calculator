package Page;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class Frame extends JFrame {
    String t1;
    String t2;
    String t3;
    String t4;
    String user_table;
    JLabel label = new JLabel("     Dashboard");
    JButton addValueButton = new JButton("Add Value");
    

    JPanel panelgreen = new JPanel() {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int width = getWidth();
            int height = getHeight();
            Color color1 = Color.decode("#1d716f");
            Color color2 = Color.decode("#0d494e");
            GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
        }
    };
    JPanel panelwhite = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int width = getWidth();
            int height = getHeight();
            Color color1 = Color.decode("#ffffff"); // Change to white
            Color color2 = Color.decode("#f0f0f0"); // Change to light gray
            GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
        }
    };

    public Frame(String user) {
        user_table = user;
        setTitle("DashBorad");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 800);
        setFocusable(false);
        JPanel panelInside = new JPanel();
        panelgreen.setPreferredSize(new Dimension(getWidth()-900, getHeight()));
        panelwhite.setPreferredSize(new Dimension(900, getHeight()));
        setLayout(new BorderLayout()); // Set the layout of the frame to BorderLayout
        add(panelgreen, BorderLayout.WEST);
        add(panelwhite, BorderLayout.CENTER); // Ensure panelwhite is added to the center
        panelwhite.setLayout(new BorderLayout()); // Change layout to BorderLayout
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Create a top panel with FlowLayout aligned to the right
        topPanel.setOpaque(false); // Make the top panel transparent
        topPanel.add(addValueButton); // Add the button to the top panel
        panelwhite.add(topPanel, BorderLayout.NORTH); // Add the top panel to the top of panelwhite
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panelgreen.setLayout(new BorderLayout()); // Set layout to BorderLayout
        panelgreen.add(label, BorderLayout.NORTH); // Add label to the top (north) of panelgreen
        addValueButton.setBackground(Color.decode("#1d716f")); // Set background color to match panelgreen
        addValueButton.setForeground(Color.WHITE); // Set text color to white
        addValueButton.setFocusable(false);
        JFrame newFrame = new JFrame("New Values");
        JPanel panelnew = new JPanel(new FlowLayout(FlowLayout.LEFT)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int width = getWidth();
                int height = getHeight();
                Color color1 = Color.decode("#d3d3d3"); // Lighter gray
                Color color2 = Color.decode("#ffffff"); // White
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, width, height);
            }
        };
        newFrame.setSize(600, 300);
        newFrame.add(panelnew);
        panelnew.setLayout(new GridLayout(5, 2, 1, 10));
        newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        newFrame.setLocationRelativeTo(Frame.this);
        JLabel label1 = new JLabel("Electricity Consumption (kWh):");
        JLabel label2 = new JLabel("Transportation (km): ");
        JLabel label3 = new JLabel("Water Usage (m^3):");
        JLabel label4 = new JLabel("Food Consumption (kg):");
        JTextField text1 = new JTextField(5); // Smaller text field size
        JTextField text2 = new JTextField(5); // Smaller text field size
        JTextField text3 = new JTextField(5); // Smaller text field size
        JTextField text4 = new JTextField(5); // Smaller text field size
        text1.setPreferredSize(new Dimension(150,50));
        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");
        submitButton.setFocusable(false);
        cancelButton.setFocusable(false);
        // Set larger font size for labels and buttons
        Font largerFont = new Font("Arial", Font.PLAIN, 18);
        label1.setFont(largerFont);
        label2.setFont(largerFont);
        label3.setFont(largerFont);
        label4.setFont(largerFont);
        submitButton.setFont(largerFont);
        cancelButton.setFont(largerFont);
        
        // Set button colors to match panelgreen
        Color buttonColor = Color.decode("#1d716f");
        submitButton.setBackground(buttonColor);
        submitButton.setForeground(Color.WHITE);
        cancelButton.setBackground(buttonColor);
        cancelButton.setForeground(Color.WHITE);
        
        // Add labels and text fields to the new panel in line
        panelnew.add(label1);
        panelnew.add(text1);
        panelnew.add(label2);
        panelnew.add(text2);
        panelnew.add(label3);
        panelnew.add(text3);
        panelnew.add(label4);
        panelnew.add(text4);
        panelnew.add(submitButton);
        panelnew.add(cancelButton);
        panelInside.setBackground(Color.WHITE);
        panelwhite.add(panelInside);

        JPanel chart1 = new JPanel(new BorderLayout()); // Use BorderLayout for chart1
        JPanel chart2 = new JPanel();
        chart1.setBackground(Color.WHITE);
        chart2.setBackground(Color.WHITE);
        JPanel chartsPanel = new JPanel(new GridLayout(1, 2, 10, 0)); // Create a panel with GridLayout for charts
        chart1.setPreferredSize(new Dimension((getWidth() - 900) / 2 - 5, 200)); // Adjust width for half of the available space
        chart2.setPreferredSize(new Dimension((getWidth() - 900) / 2 - 5, 200)); // Adjust width for half of the available space
        chartsPanel.add(chart1);
        chartsPanel.add(chart2);
        panelwhite.add(chartsPanel, BorderLayout.CENTER); // Add the charts panel to the center of panelwhite

        panelInside.setPreferredSize(new Dimension(getWidth() - 900, 400)); // Adjust the height as needed
        panelwhite.add(panelInside, BorderLayout.SOUTH); // Add the panel to the center
        addValueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newFrame.setVisible(true);
            }
        });
        display_value dis=new display_value();

        JLabel dispLabel = new JLabel(dis.main(user));
        //JLabel dispLabel = new JLabel("<html>asnffa<br>asfp</html>");

        dispLabel.setForeground(Color.WHITE); // Set the text color to white
        dispLabel.setFont(new Font("Arial", Font.BOLD, 15)); // Increase the font size
        panelgreen.add(dispLabel);


        dispLabel.setHorizontalAlignment(JLabel.CENTER); // Center the text horizontally
        dispLabel.setVerticalAlignment(JLabel.CENTER); // Center the text vertically
        liner_chart lChart =new liner_chart(user);
        xchart2 xchart2 = new xchart2(user);
        xchart chart = new xchart(user);
        chart1.add(xchart2, BorderLayout.CENTER); // Add xchart2 to the center of chart1
        chart2.add(lChart,BorderLayout.CENTER);
        panelInside.add(chart); 
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String message = String.format(
                    "Electricity Consumption: %s kWh\nTransportation: %s km\nWater Usage: %s m^3\nFood Consumption: %s kg",
                    text1.getText(), text2.getText(), text3.getText(), text4.getText()
                );
                JOptionPane.showMessageDialog(newFrame, message, "Entered Values", JOptionPane.INFORMATION_MESSAGE);
                t1 = text1.getText();
                t2 = text2.getText();
                t3 = text3.getText();
                t4 = text4.getText();   
                newFrame.dispose(); // Close the new panel after displaying the message

                insert(user);
                panelInside.removeAll(); // Clear the panel before adding the updated chart
                panelInside.add(new xchart(user)); // Add the updated chart to panelInside
                panelInside.revalidate(); // Refresh the panel to display the updated chart

                chart1.removeAll();
                chart1.add(new xchart2(user));
                chart1.revalidate();

                chart2.removeAll();
                chart2.add(new liner_chart(user));
                chart2.revalidate();

                
               // display_value newdis=new display_value();
                dispLabel.setText(new display_value().main(user));
                
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newFrame.dispose();  
            }
        });
    }

    public void insert(String users) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            // Establish a connection to the database
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "tiger");

            // Create a SQL insert statement
            String sql = "INSERT INTO "+users+" (electricity, transportation, water, food) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            // Set the values for the prepared statement
            pstmt.setString(1, t1);
            pstmt.setString(2, t2);
            pstmt.setString(3, t3);
            pstmt.setString(4, t4);

            // Execute the insert statement
            pstmt.executeUpdate();
            calculation cal=new calculation();
            cal.main(users);
            value_checker val=new value_checker();
            JOptionPane.showMessageDialog(this, "Data inserted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            val.main(users);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close the resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Dash {
    public static void main(String user) {
        Frame f = new Frame(user);
        f.setVisible(true);
    }
}
