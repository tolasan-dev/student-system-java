package Studentsystem.com;

import Studentsystem.com.Placeholder.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class StudentLogin extends JFrame {

    private PlaceholderTextField usernameField;
    private PlaceholderPasswordField passwordField;
    private ConnectingDatabase db;

    public StudentLogin() {
        // Set up the frame
        setTitle("User Login");
        setSize(510, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Use null layout for absolute positioning

        // Initialize database connection
        db = new ConnectingDatabase();

        // Create JPanel for the left side of the login page
        JPanel pleft = new JPanel();
        pleft.setBackground(new Color(179, 94, 255));
        pleft.setLayout(null);
        pleft.setBounds(0, 0, 200, 300);
        add(pleft);

        // Add a welcome message
        JLabel welcomeLabel = new JLabel("<html><center>" +
                "<h1 style='color: #ffffff;'>Welcome to</h1>" +
                "<h2 style='color: #00FFFF;'>Student System</h2></center>" +
                "</html>", SwingConstants.CENTER);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBounds(10, 50, 180, 100);
        pleft.add(welcomeLabel);

        // Create and set bounds for username label and field with placeholder
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(250, 0, 200, 30);
        add(userLabel);

        usernameField = new PlaceholderTextField("Enter Username");
        usernameField.setBounds(250, 30, 200, 30);
        add(usernameField);

        // Create and set bounds for password label and field with placeholder
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(250, 60, 100, 30);
        add(passwordLabel);

        passwordField = new PlaceholderPasswordField("Enter Password");
        passwordField.setBounds(250, 90, 200, 30);
        add(passwordField);

        // Create and set bounds for the Submit button
        JButton submitButton = new JButton("Login");
        submitButton.setBounds(250, 150, 200, 30);
        submitButton.setBackground(new Color(153, 94, 255));
        submitButton.setForeground(Color.white);
        add(submitButton);

        // Add action listener to the submit button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        // Create and set bounds for the Register button
        JButton registerButton = new JButton("<html><u>Register New User</u></html>");
        registerButton.setBounds(250, 190, 200, 30);
        registerButton.setBackground(new Color(179, 94, 255));
        registerButton.setForeground(new Color(246, 42, 144));
        registerButton.setBorderPainted(false); // Remove the border
        registerButton.setContentAreaFilled(false); // Remove the background fill
        registerButton.setFocusPainted(false); // Remove focus painting
        add(registerButton);

        // Add action listener to the register button
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RegisterPage registerPage = new RegisterPage();

                registerPage.setVisible(true);
                dispose();

            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());


        if (db.authenticateUser(username, password)) {
            // Login successful, proceed to the next screen or functionality

            Adminhome adminhome = new Adminhome();
            adminhome.setVisible(true);
            dispose();
        } else {
            // Login failed, show error message
            JOptionPane.showMessageDialog(this, "Invalid username or password. Please try again.");
        }
    }

    private void openRegistrationForm() {
        // Open the registration form
        RegisterStudent registerStudent = new RegisterStudent();
        registerStudent.setVisible(true);
        dispose(); // Close the login window
    }
    // In StudentLogin class...





    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentLogin().setVisible(true));
    }
}
