import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.*;
import java.sql.*;

import Page.*;

class frame extends JFrame {
    JButton button2 = new JButton("Create Account");
    JButton button3 = new JButton("Login");
    JButton button4 = new JButton("Sign IN");
    JLabel label2 = new JLabel("Username : ");
    JLabel label3 = new JLabel("Password : ");
    JLabel label4 = new JLabel("Email : ");
    JTextField textfield1 = new JTextField("");
    JPasswordField textfield2 = new JPasswordField("");
    JTextField textfield3 = new JTextField("");
    JLabel labelAbout = new JLabel("Track and analyze your carbon footprint effortlessly");
    JButton button1 = new JButton("Create Account");
    JLabel label1 = new JLabel("Welcome back!");
    JPanel panelempty = new JPanel();
    ImageIcon imageIcon = new ImageIcon("resources/earth-asia.png");
    Image image = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH); // Scale the image
    JLabel imageLabel = new JLabel(new ImageIcon(image)); // Create image label with scaled image
    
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
    JPanel panelgreen = new JPanel() {
        @Override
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
    JPanel panel = new JPanel();
    JButton button = new JButton();
    // Constructor
    public frame() {
        setVisible(true);
        setResizable(false);
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        panelempty.setPreferredSize(new Dimension(900, 600));
        panelempty.setBackground(Color.WHITE);
        panelgreen.setPreferredSize(new Dimension(450, 600));
        panelwhite.setPreferredSize(new Dimension(450, 600));
        add(panelempty, BorderLayout.CENTER);
        add(panelgreen, BorderLayout.WEST);
        add(panelwhite, BorderLayout.EAST);
        button1.setOpaque(false);
        button1.setContentAreaFilled(false);
        button1.setBorderPainted(false);
        button1.setFocusable(false);
        button1.setPreferredSize(new Dimension(140, 40)); // Make the button larger
        button1.setFont(new Font("Arial", Font.BOLD, 13)); // Make the text larger
        button1.setForeground(Color.decode("#1d716f")); // Make the text color match panelgreen color
        button1.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Color.decode("#ffffff"), 0, c.getHeight(), Color.decode("#f0f0f0"));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 15, 15);
                super.paint(g, c);
            }
        });
        label1.setFont(new Font("Arial", Font.BOLD, 24)); // Make the label text larger
        label1.setForeground(Color.WHITE); // Make the label text color white
        panelgreen.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelgreen.add(imageLabel, gbc); // Add imageLabel to panelgreen
        gbc.gridy = 1;
        panelgreen.add(label1, gbc); // Add label1 to panelgreen
        gbc.gridy = 2;
        gbc.insets = new Insets(20, 0, 0, 0); // Add some padding
        panelgreen.add(button1, gbc); // Add button1 to the center

        gbc.gridy = 4;
        gbc.insets = new Insets(40, 0, 0, 0); // Add more padding for labelAbout
        labelAbout.setFont(new Font("Arial", Font.PLAIN, 15)); // Set font for labelAbout
        labelAbout.setForeground(Color.WHITE); // Set text color for labelAbout
        panelgreen.add(labelAbout, gbc); // Add labelAbout to panelgreen

        panelwhite.setLayout(new GridBagLayout());
        GridBagConstraints gbcWhite = new GridBagConstraints();
        gbcWhite.gridx = 0;
        gbcWhite.gridy = 0;
        gbcWhite.insets = new Insets(10, 10, 10, 10);
        panelwhite.add(label2, gbcWhite); // Add label2 to panelwhite
        gbcWhite.gridx = 1;
        textfield1.setPreferredSize(new Dimension(200, 30)); // Adjust textfield1 size
        panelwhite.add(textfield1, gbcWhite); // Add textfield1 to panelwhite
        gbcWhite.gridx = 0;
        gbcWhite.gridy = 1;
        panelwhite.add(label3, gbcWhite); // Add label3 to panelwhite
        gbcWhite.gridx = 1;
        textfield2.setPreferredSize(new Dimension(200, 30)); // Adjust textfield2 size
        panelwhite.add(textfield2, gbcWhite); // Add textfield2 to panelwhite
        gbcWhite.gridx = 0;
        gbcWhite.gridy = 2;
        panelwhite.add(label4, gbcWhite); // Add label4 to panelwhite
        gbcWhite.gridx = 1;
        textfield3.setPreferredSize(new Dimension(200, 30)); // Adjust textfield3 size
        panelwhite.add(textfield3, gbcWhite); // Add textfield3 to panelwhite
        gbcWhite.gridx = 1;
        gbcWhite.gridy = 3;
        gbcWhite.insets = new Insets(20, 0, 0, 0); // Add some padding
        //button visibility
        button4.setVisible(false);
        textfield3.setVisible(false);
        label4.setVisible(false);

        button3.setOpaque(false);
        button3.setContentAreaFilled(false);
        button3.setBorderPainted(false);
        button3.setFocusable(false);
        button3.setPreferredSize(new Dimension(140, 40)); // Make the button larger
        button3.setFont(new Font("Arial", Font.BOLD, 15)); // Make the text larger
        button3.setForeground(Color.WHITE); // Make the text color white
        button3.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Color.decode("#1d716f"), 0, c.getHeight(), Color.decode("#0d494e"));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 15, 15);
                super.paint(g, c);
            }
        });
        panelwhite.add(button3, gbcWhite); // Add button3 to panelwhite

        gbcWhite.gridy = 4;
        button4.setOpaque(false);
        button4.setContentAreaFilled(false);
        button4.setBorderPainted(false);
        button4.setFocusable(false);
        button4.setPreferredSize(new Dimension(140, 40)); // Make the button larger
        button4.setFont(new Font("Arial", Font.BOLD, 15)); // Make the text larger
        button4.setForeground(Color.WHITE); // Make the text color white
        button4.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Color.decode("#1d716f"), 0, c.getHeight(), Color.decode("#0d494e"));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 15, 15);
                super.paint(g, c);
            }
        });
        
        panelwhite.add(button4,gbcWhite); // Add button4 to panelwhite
        
        button1.addActionListener(new ActionListener() {
            private boolean moved = false;

            @Override
            public void actionPerformed(ActionEvent e) {
                label1.setVisible(false);
                button1.setVisible(false);

                if (!moved) {
                    Timer timerGreen = new Timer(5, new ActionListener() { // Adjust speed
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (panelgreen.getX() < getWidth() - panelgreen.getWidth()) {
                                panelgreen.setLocation(panelgreen.getX() + 10, panelgreen.getY()); // Adjust step size
                            } else {
                                ((Timer) e.getSource()).stop();
                            }
                        }
                    });

                    Timer timerWhite = new Timer(5, new ActionListener() { // Adjust speed
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (panelwhite.getX() > 0) {
                                panelwhite.setLocation(panelwhite.getX() - 10, panelwhite.getY()); // Adjust step size
                            } else {
                                ((Timer) e.getSource()).stop();
                            }
                        }
                    });

                    timerGreen.start();
                    timerWhite.start();

                    Timer finalTimer = new Timer(5, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            
                            if (!timerGreen.isRunning() && !timerWhite.isRunning()) {
                                ((Timer) e.getSource()).stop();
                                remove(panelgreen);
                                remove(panelwhite);
                                add(panelgreen, BorderLayout.EAST);
                                add(panelwhite, BorderLayout.WEST);
                                label1.setText("Your journey begins here"); // Change label text
                                button1.setText("Login"); // Change button text
                                label1.setVisible(true);
                                button1.setVisible(true);
                                button3.setVisible(false);
                                button4.setVisible(true);
                                textfield3.setVisible(true);
                                label4.setVisible(true);
                                //admin.setVisible(false);
                                revalidate();
                                repaint();
                                
                                moved = true;
                            }
                        }
                    });
                    finalTimer.start();
                } else {
                    Timer timerGreen = new Timer(5, new ActionListener() { // Adjust speed
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (panelgreen.getX() > 0) {
                                panelgreen.setLocation(panelgreen.getX() - 10, panelgreen.getY()); // Adjust step size
                            } else {
                                ((Timer) e.getSource()).stop();
                            }
                        }
                    });

                    Timer timerWhite = new Timer(5, new ActionListener() { // Adjust speed
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (panelwhite.getX() < getWidth() - panelwhite.getWidth()) {
                                panelwhite.setLocation(panelwhite.getX() + 10, panelwhite.getY()); // Adjust step size
                            } else {
                                ((Timer) e.getSource()).stop();
                            }
                        }
                    });

                    timerGreen.start();
                    timerWhite.start();

                    Timer finalTimer = new Timer(5, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (!timerGreen.isRunning() && !timerWhite.isRunning()) {
                                ((Timer) e.getSource()).stop();
                                remove(panelgreen);
                                remove(panelwhite);
                                add(panelgreen, BorderLayout.WEST);
                                add(panelwhite, BorderLayout.EAST);
                                label1.setText("Welcome back!"); // Change label text
                                button1.setText("Sign IN"); // Change button text
                                button3.setVisible(true);
                                button4.setVisible(false);
                                textfield3.setVisible(false);
                                label4.setVisible(false);
                                label1.setVisible(true);
                                button1.setVisible(true);
                                //admin.setVisible(true);
                                revalidate();
                                repaint();
                                moved = false;
                            }
                        }
                    });
                    finalTimer.start();
                }
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (textfield1.getText().isEmpty() || textfield2.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in Username and Password", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    //login
                    System.out.println(""+textfield1.getText());
                    login l = new login(textfield1.getText(), textfield2.getText(), frame.this);
                }
            }
        });
        EmailValidator emailValidator=new EmailValidator();
        button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (textfield1.getText().isEmpty() || textfield2.getText().isEmpty() || textfield3.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    
                } else {
                    if (emailValidator.main(textfield3.getText())) {
                        new userCreate(textfield1.getText(), textfield2.getText(), textfield3.getText());
                    }else{
                        JOptionPane.showMessageDialog(null, "Email is not vaild", "Error", JOptionPane.ERROR_MESSAGE);
                        System.out.println("oiinon");
                        
                    }
                    
                }
            }
        });
    }
}

//login class
class login {
    public login(String user, String pass, JFrame frame) {
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";
        String dbPassword = "tiger";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
                System.out.println("Connected to mydb successfully!");
                String searchQuery = "SELECT * FROM users WHERE Name = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(searchQuery)) {
                    preparedStatement.setString(1, user);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        String storedPassword = resultSet.getString("Password");
                        if (storedPassword.equals(pass)) {
                            frame.setVisible(false);
                            JOptionPane.showMessageDialog(null, "Successfully logged in");
                            Dash dash = new Dash();
                            dash.main(user);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid password. Please try again.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid username. Please try again.");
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
// new user create
class userCreate{
    public userCreate(String user,String password,String email){
        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";  
        String dbPassword = "tiger";  
        int i=0;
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
                            JOptionPane.showMessageDialog(null, "Account is already created!", "Error", JOptionPane.ERROR_MESSAGE);
                            System.out.println("Account is already created!");
                        } else {
                            // Check if the username is already registered
                            String usernameCheckQuery = "SELECT * FROM users WHERE Name = '" + user + "'";
                            try (ResultSet usernameResultSet = statement.executeQuery(usernameCheckQuery)) {
                                if (usernameResultSet.next()) {
                                    JOptionPane.showMessageDialog(null, "Username is already taken!", "Error", JOptionPane.ERROR_MESSAGE);
                                } else {
                                    // Check if the email is already registered
                                    String emailCheckQuery = "SELECT * FROM users WHERE Email = '" + email + "'";
                                    try (ResultSet emailResultSet = statement.executeQuery(emailCheckQuery)) {
                                        if (emailResultSet.next()) {
                                            JOptionPane.showMessageDialog(null, "Email is already registered!", "Error", JOptionPane.ERROR_MESSAGE);
                                        } else {
                                            // Insert a new user
                                            if (Page.Password_checker.passwordChecker(password)) {
                                                String insertQuery = "INSERT INTO users (Name, Email, password) VALUES ('" + user + "', '" + email + "', '" + password + "')";
                                                int rowsAffected = statement.executeUpdate(insertQuery);

                                                if (rowsAffected > 0) {
                                                    System.out.println("A new user was inserted successfully!");
                                                    JOptionPane.showMessageDialog(null, "Account created successfully!");
                                                    User_db u = new User_db();
                                                    u.main(user);
                                                } else {
                                                    JOptionPane.showMessageDialog(null, "Password must have at least one uppercase letter, one lowercase letter, one digit and one special character!", "Error", JOptionPane.ERROR_MESSAGE);
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, "Password must have at least one uppercase letter, one lowercase letter, one digit and one special character!", "Error", JOptionPane.ERROR_MESSAGE);
                                            }
                                        }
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


// main class
public class Main {
    public static void main(String[] args) {
        frame f = new frame();
    }
}
