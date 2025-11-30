package Studentsystem.com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Adminhome extends JFrame {

    private ConnectingDatabase dbConnection;

    public Adminhome() {
        // Initialize the database connection
        dbConnection = new ConnectingDatabase();

        // Set the title of the frame
        setTitle("Admin Home");

        // Set the size of the frame
        setSize(800, 600);  // Adjust the size according to your preference
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);  // Set layout to null for absolute positioning

        // Create the left panel with buttons
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(255, 255, 255));
        leftPanel.setLayout(null);  // No layout manager
        leftPanel.setBounds(0, 0, 200, 600);  // Position and size of the left panel

        JButton addNewStudentButton = new JButton("Add new Students");
        addNewStudentButton.setBounds(20, 50, 160, 30);
        addNewStudentButton.setBackground(new Color(179, 94, 255));
        addNewStudentButton.setForeground(Color.white);
        leftPanel.add(addNewStudentButton);

        JButton insertNewResultButton = new JButton("Insert new Result");
        insertNewResultButton.setBounds(20, 100, 160, 30);
        insertNewResultButton.setBackground(new Color(179, 94, 255));
        insertNewResultButton.setForeground(Color.white);
        leftPanel.add(insertNewResultButton);

        JButton registeredStudentsButton = new JButton("Registered Students");
        registeredStudentsButton.setBounds(20, 150, 160, 30);
        registeredStudentsButton.setBackground(new Color(179, 94, 255));
        registeredStudentsButton.setForeground(Color.white);
        leftPanel.add(registeredStudentsButton);

        JButton allStudentsResultButton = new JButton("All students Result");
        allStudentsResultButton.setBounds(20, 200, 160, 30);
        allStudentsResultButton.setForeground(Color.white);
        allStudentsResultButton.setBackground(new Color(179, 94, 255));
        leftPanel.add(allStudentsResultButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(20, 500, 160, 30);
        logoutButton.setForeground(Color.white);
        logoutButton.setBackground(new Color(173, 108, 255));
        leftPanel.add(logoutButton);

        // Create the right panel with form elements
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);  // No layout manager
        rightPanel.setBounds(200, 0, 600, 600);  // Position and size of the right panel
        rightPanel.setBackground(new Color(167, 96, 255, 250));

        // Adding labels and text fields to the right panel
        JLabel text = new JLabel("Student Management ");
        text.setBounds(200, 10, 280, 20);
        text.setForeground(Color.white);
        text.setFont(new Font("Arial", Font.BOLD, 16));
        rightPanel.add(text);

        JLabel highschool = new JLabel("HighSchool:");
        highschool.setBounds(50, 50, 100, 30);
        rightPanel.add(highschool);  // Corrected from adding to itself

        JTextField hghschool = new JTextField();
        hghschool.setBounds(200, 50, 200, 30);  // Corrected position
        rightPanel.add(hghschool);

        JLabel branchNameLabel = new JLabel("Branch Name");
        branchNameLabel.setBounds(50, 100, 100, 30);
        rightPanel.add(branchNameLabel);

        JTextField Bname = new JTextField();
        Bname.setBounds(200, 100, 200, 30);  // Corrected position
        rightPanel.add(Bname);

        JLabel rollNumberLabel = new JLabel("Roll Number");
        rollNumberLabel.setBounds(50, 150, 100, 30);
        rightPanel.add(rollNumberLabel);

        JTextField rollNumberField = new JTextField();
        rollNumberField.setBounds(200, 150, 200, 30);
        rightPanel.add(rollNumberField);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 200, 100, 30);
        rightPanel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 200, 200, 30);
        rightPanel.add(nameField);

        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setBounds(50, 250, 100, 30);
        rightPanel.add(genderLabel);

        JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        genderCombo.setBounds(200, 250, 200, 30);
        rightPanel.add(genderCombo);

        JButton createButton = new JButton("Create");
        createButton.setBounds(200, 350, 100, 30);
        rightPanel.add(createButton);

        // Add the panels to the frame
        add(leftPanel);
        add(rightPanel);

        // Action listeners for the buttons
        insertNewResultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InsertNewResult insertNewResult = new InsertNewResult();
                insertNewResult.setVisible(true);
                dispose(); // Close the current window
            }
        });

        registeredStudentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RegisterStudent registerStudent = new RegisterStudent();
                registerStudent.setVisible(true);
                dispose(); // Close the current window
            }
        });

        allStudentsResultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AllStudentResult studentResult = new AllStudentResult();
                studentResult.setVisible(true);
                dispose(); // Close the current window
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HomePage homePage = new HomePage();
                homePage.setVisible(true);
                dispose(); // Close the current window
            }
        });

        addNewStudentButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // Example: Insert a new student into the database
                try {
                    Connection connection = dbConnection.getConnection();
                    String sql = "INSERT INTO students (name, highschool, branch, roll_number, gender) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement preparedStatement = connection.prepareStatement(sql);

                    // Set the parameters (you may retrieve these values from text fields)
                    preparedStatement.setString(1, nameField.getText());
                    preparedStatement.setString(2, hghschool.getText());
                    preparedStatement.setString(3, Bname.getText());
                    preparedStatement.setString(4, rollNumberField.getText());
                    preparedStatement.setString(5, genderCombo.getSelectedItem().toString());

                    // Execute the insert operation
                    int rowsInserted = preparedStatement.executeUpdate();
                    if (rowsInserted > 0) {
                        JOptionPane.showMessageDialog(null, "A new student was added successfully!");
                    }

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Failed to add the student.");
                }

                dispose(); // Close the current window
            }
        });

    }

    public static void main(String[] args) {
        Adminhome am = new Adminhome();
        am.setVisible(true);
    }
}
