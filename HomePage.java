package Studentsystem.com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePage extends JFrame {

    public HomePage() {
        // Set the frame properties
        setTitle("Background Image Example");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Use null layout to set bounds manually

        // Create a custom JPanel that draws the background image
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Load the image
                ImageIcon icon = new ImageIcon("C:\\picture\\homepage.jpg"); // Ensure the path is correct
                Image image = icon.getImage();
                // Get the size of the panel
                int panelWidth = getWidth();
                int panelHeight = getHeight();                // Draw the image on the panel, scaling it to fit the panel's size
                g.drawImage(image, 0, 0, panelWidth, panelHeight, this);
            }
        };

        // Set the bounds for the background panel
        backgroundPanel.setBounds(50, 50, 700, 500); // x, y, width, height

        // Set layout to null to use setBounds
        backgroundPanel.setLayout(null);

        // Create and configure the "Student" button
        JButton studentButton = new JButton("Student");
        studentButton.setBackground(new Color(179, 94, 255)); // Set button color
        studentButton.setOpaque(true); // Make sure the background color is visible
        studentButton.setBounds(50, 450, 100, 30); // x, y, width, height

        // Create and configure the "Admin" button
        JButton adminButton = new JButton("Admin");
        adminButton.setBackground(new Color(94, 179, 255)); // Set button color
        adminButton.setOpaque(true); // Make sure the background color is visible
        adminButton.setBounds(200, 450, 100, 30); // x, y, width, height

        // Add the buttons to the background panel
        backgroundPanel.add(studentButton);
        backgroundPanel.add(adminButton);

        // Add the background panel to the frame
        add(backgroundPanel);

        // Make the frame visible
        setVisible(true);

        adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               StudentLogin studentLogin = new StudentLogin();
               studentLogin.setVisible(true);
               dispose();
            }
        });


        studentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

//                Studenthomepage studenthomepage = new Studenthomepage();
//                studenthomepage.setVisible(true);
//                dispose();


                AllStudentResult allStudentResult = new AllStudentResult();
                allStudentResult.setVisible(true);
                dispose();


            }
        });



    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new HomePage());


    }
}
