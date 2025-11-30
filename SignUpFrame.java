package Studentsystem.com;


import Studentsystem.com.Placeholder.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SignUpFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private ConnectingDatabase db;

    private PlaceholderPasswordField passwordFd;

    private PlaceholderTextField username;

    public SignUpFrame(ConnectingDatabase db) {
        this.db = db;

        // Set up the frame
        setTitle("Sign Up");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Use null layout for absolute positioning

        // Create and set bounds for username label and field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 30, 100, 30);
        add(userLabel);

        usernameField = new JTextField(15);
        usernameField.setBounds(150, 30, 150, 30);
        add(usernameField);

        // Create and set bounds for password label and field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField(15);
        passwordField.setBounds(150, 70, 150, 30);
        add(passwordField);

        // Create and set bounds for the Sign Up button
        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(100, 110, 150, 30);
        signUpButton.setBackground(new Color(179, 94, 255));
        signUpButton.setForeground(Color.white);
        add(signUpButton);

        // Add action listener to the sign up button
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSignUp();
            }
        });
        // Add method for lock when user enter number

        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
            }
        });
    }

    // Method for handleSignup user,pass, if user match is success
    private void handleSignUp() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (db.registerUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Sign up successful! You can now log in.");
            dispose(); // Close the frame after successful sign up
        } else {
            JOptionPane.showMessageDialog(this, "Sign up failed. Please try again.");
        }
    }
}
