package Studentsystem.com;

import Studentsystem.com.Placeholder.PlaceholderPasswordField;
import Studentsystem.com.Placeholder.PlaceholderTextField;
import javax.swing.*;
import java.awt.*;

public class RegisterPage extends JFrame {

    private PlaceholderTextField usernameField;
    private PlaceholderPasswordField passwordField;
    private PlaceholderPasswordField confirmPasswordField;
    private JButton registerButton;

    public RegisterPage() {
        // Set up the frame
        setTitle("Register New User");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Use null layout for absolute positioning

        // Create and set bounds for the username label and text field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 30, 100, 30);
        userLabel.setForeground(new Color(174, 84, 255));
        add(userLabel);

        usernameField = new PlaceholderTextField("Enter Username");
        usernameField.setBounds(160, 30, 170, 30);
        add(usernameField);

        // Create and set bounds for the password label and text field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 100, 30);
        passwordLabel.setForeground(new Color(174, 84, 255));
        add(passwordLabel);

        passwordField = new PlaceholderPasswordField("Enter Password");
        passwordField.setBounds(160, 70, 170, 30);
        add(passwordField);

        // Create and set bounds for the confirm password label and text field
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(50, 110, 120, 30);
        confirmPasswordLabel.setForeground(new Color(174, 84, 255));
        add(confirmPasswordLabel);

        confirmPasswordField = new PlaceholderPasswordField("Confirm Password");
        confirmPasswordField.setBounds(160, 110, 170, 30);
        add(confirmPasswordField);

        // Create and set bounds for the Register button
        registerButton = new JButton("Register");
        registerButton.setBounds(130, 160, 90, 30);
        registerButton.setBackground(new Color(174, 84, 255));
        registerButton.setForeground(Color.WHITE);
        add(registerButton);

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(174, 84, 255));
        btnBack.setBounds(240, 160, 90, 30);
        btnBack.setForeground(Color.WHITE);
        add(btnBack);

        // Add action listeners for the buttons
        registerButton.addActionListener(e -> handleRegistration());
        btnBack.addActionListener(e -> handleBack());
    }

    private void handleRegistration() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Perform validation checks (e.g., matching passwords)
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.");
            return;
        }

        // Proceed with user registration (e.g., save to database)
        ConnectingDatabase db = new ConnectingDatabase();
        if (db.registerUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Registration successful!");
            dispose(); // Close the registration window
            new StudentLogin().setVisible(true); // Open the login page
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Please try again.");
        }
    }

    private void handleBack() {
        // Close the registration window and open the login page
        dispose();
        new StudentLogin().setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegisterPage().setVisible(true));
    }
}
