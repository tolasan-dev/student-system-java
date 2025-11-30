package Studentsystem.com;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterStudent extends JFrame {

    // Constructor to set up the form
    public RegisterStudent() {
        // Set up the frame
        setTitle("Register");
        setSize(800, 600);  // Adjust the size according to your preference
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);  // Set layout to null for absolute positioning

        // Create the left panel with buttons
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setLayout(null);  // No layout manager
        leftPanel.setBounds(0, 0, 200, 600);  // Position and size of the left panel

        JButton addNewStudentButton = createButton("Add new Students", 20, 50);
        JButton insertNewResultButton = createButton("Insert new Result", 20, 100);
        JButton registeredStudentsButton = createButton("Registered Students", 20, 150);
        JButton allStudentsResultButton = createButton("All students Result", 20, 200);


        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(20, 500, 160, 30);
        logoutButton.setForeground(Color.white);
        logoutButton.setBackground(new Color(173, 108, 255));
        leftPanel.add(logoutButton);
        leftPanel.add(logoutButton);

        // Add buttons to the left panel
        leftPanel.add(addNewStudentButton);
        leftPanel.add(insertNewResultButton);
        leftPanel.add(registeredStudentsButton);
        leftPanel.add(allStudentsResultButton);
        leftPanel.add(logoutButton);

        // Right Panel (pright)
        JPanel pright = new JPanel();
        pright.setLayout(null);  // No layout manager
        pright.setBounds(200, 0, 600, 600);  // Position and size of the right panel
        pright.setBackground(new Color(179, 94, 255));  // Set the background color of the right panel

        // Adding a title label to the right panel
        JLabel lblTitle = new JLabel("Student Result Management System");
        lblTitle.setBounds(80, 10, 280, 20);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        pright.add(lblTitle);

        // Define column names
        String[] columnNames = {"Course Name", "Branch Name", "Roll Name", "Name", "Gender"};

        // Define data for the table
        Object[][] data = {};  // Empty data initially

        // Create the table with column names and data
        JTable studentTable = new JTable(data, columnNames);


        // Set background color for the table header (navbar)
        studentTable.getTableHeader().setBackground(new Color(179, 94, 255));
        studentTable.getTableHeader().setForeground(Color.WHITE);

        // Create a scroll pane to contain the table
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBounds(10, 50, 565, 500);  // Position and size of the scroll pane

        // Add the scroll pane to the right panel
        pright.add(scrollPane);

        // Add panels to the frame
        add(leftPanel);
        add(pright);

        // Button actions
        addNewStudentButton.addActionListener(e -> openFrame(new Adminhome()));
        insertNewResultButton.addActionListener(e -> openFrame(new InsertNewResult()));
        registeredStudentsButton.addActionListener(e -> openFrame(new RegisterStudent()));
        allStudentsResultButton.addActionListener(e -> openFrame(new AllStudentResult()));
        logoutButton.addActionListener(e -> openFrame(new HomePage()));
    }

    // Helper method to create buttons
    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 160, 30);
        button.setBackground(new Color(179, 94, 255));
        button.setForeground(Color.WHITE);
        return button;
    }

    // Helper method to open a new frame and close the current one
    private void openFrame(JFrame frame) {
        frame.setVisible(true);
        dispose();
    }

    public static void main (String [] args) {

        RegisterStudent registerStudent = new RegisterStudent();
        registerStudent.setVisible(true);
    }

}
