package Studentsystem.com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertNewResult extends JFrame {

    // Constructor to set up the form
    public InsertNewResult() {
        setTitle("Insert Student Results");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(172, 77, 255, 226));
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 200, 600);

        JButton addNewStudentButton = new JButton("Add new Students");
        addNewStudentButton.setBounds(20, 50, 160, 30);
        leftPanel.add(addNewStudentButton);
        addNewStudentButton.setBackground(Color.WHITE);
        addNewStudentButton.setForeground(new Color(172, 77, 255, 226));

        JButton insertNewResultButton = new JButton("Insert new Result");
        insertNewResultButton.setBounds(20, 100, 160, 30);
        insertNewResultButton.setForeground(new Color(172, 77, 255, 226));
        insertNewResultButton.setBackground(new Color(253, 250, 255));
        leftPanel.add(insertNewResultButton);

        JButton registeredStudentsButton = new JButton("Registered Students");
        registeredStudentsButton.setBounds(20, 150, 160, 30);
        registeredStudentsButton.setForeground(new Color(172, 77, 255, 226));
        registeredStudentsButton.setBackground(new Color(253, 250, 255));
        leftPanel.add(registeredStudentsButton);

        JButton allStudentsResultButton = new JButton("All students Result");
        allStudentsResultButton.setBounds(20, 200, 160, 30);
        allStudentsResultButton.setForeground(new Color(172, 77, 255, 226));
        allStudentsResultButton.setBackground(new Color(253, 250, 255));
        leftPanel.add(allStudentsResultButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(20, 500, 160, 30);
        logoutButton.setForeground(new Color(172, 77, 255, 226));
        logoutButton.setBackground(new Color(253, 250, 255));
        leftPanel.add(logoutButton);

        JPanel pright = new JPanel();
        pright.setLayout(null);
        pright.setBounds(200, 0, 600, 600);
        pright.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Student Management");
        lblTitle.setBounds(200, 10, 280, 20);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(Color.DARK_GRAY);

        JLabel lblRollNumber = new JLabel("Roll Number:");
        lblRollNumber.setBounds(20, 50, 100, 20);
        JTextField txtRollNumber = new JTextField();
        txtRollNumber.setBounds(150, 50, 180, 25);

        JLabel lblPhysics = new JLabel("Physics:");
        lblPhysics.setBounds(20, 90, 100, 20);
        JTextField txtPhysics = new JTextField();
        txtPhysics.setBounds(150, 90, 180, 25);

        JLabel lblChemistry = new JLabel("Chemistry:");
        lblChemistry.setBounds(20, 130, 100, 20);
        JTextField txtChemistry = new JTextField();
        txtChemistry.setBounds(150, 130, 180, 25);

        JLabel lblMathematics = new JLabel("Mathematics:");
        lblMathematics.setBounds(20, 170, 100, 20);
        JTextField txtMathematics = new JTextField();
        txtMathematics.setBounds(150, 170, 180, 25);

        JLabel lblEnglish = new JLabel("English:");
        lblEnglish.setBounds(20, 210, 100, 20);
        JTextField txtEnglish = new JTextField();
        txtEnglish.setBounds(150, 210, 180, 25);

        JLabel lblKhmer = new JLabel("Khmer:");
        lblKhmer.setBounds(20, 250, 100, 20);
        JTextField txtKhmer = new JTextField();
        txtKhmer.setBounds(150, 250, 180, 25);

        JLabel lblBiology = new JLabel("Biology:");
        lblBiology.setBounds(20, 290, 100, 20);
        JTextField txtBiology = new JTextField();
        txtBiology.setBounds(150, 290, 180, 25);

        JLabel lblHistory = new JLabel("History:");
        lblHistory.setBounds(20, 330, 100, 20);
        JTextField txtHistory = new JTextField();
        txtHistory.setBounds(150, 330, 180, 25);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(150, 370, 80, 30);
        btnSave.setBackground(new Color(236, 35, 143));

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(250, 370, 80, 30);
        btnClear.setBackground(new Color(35, 189, 236));
        pright.add(btnClear);

        // Add action listener to the Save button
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveStudentResults(
                        txtRollNumber.getText(),
                        txtPhysics.getText(),
                        txtChemistry.getText(),
                        txtMathematics.getText(),
                        txtEnglish.getText(),
                        txtKhmer.getText(),
                        txtBiology.getText(),
                        txtHistory.getText()
                );
            }
        });

        // Add action listeners to other buttons here...

        pright.add(lblTitle);
        pright.add(lblRollNumber);
        pright.add(txtRollNumber);
        pright.add(lblPhysics);
        pright.add(txtPhysics);
        pright.add(lblChemistry);
        pright.add(txtChemistry);
        pright.add(lblMathematics);
        pright.add(txtMathematics);
        pright.add(lblEnglish);
        pright.add(txtEnglish);
        pright.add(lblKhmer);
        pright.add(txtKhmer);
        pright.add(lblBiology);
        pright.add(txtBiology);
        pright.add(lblHistory);
        pright.add(txtHistory);
        pright.add(btnSave);

        add(leftPanel);
        add(pright);
    }

    private void saveStudentResults(String rollNumber, String physics, String chemistry, String mathematics, String english, String khmer, String biology, String history) {
        Connection connection = DatabaseConnection.getConnection();
        if (connection != null) {
            String sql = "INSERT INTO tbstudent (roll_number, subject, total_marks, passing_marks, marks_obtained) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, Integer.parseInt(rollNumber));

                // Insert details for each subject
                String[] subjects = {"Physics", "Chemistry", "Mathematics", "English", "Khmer", "Biology", "History"};
                String[] marks = {physics, chemistry, mathematics, english, khmer, biology, history};

                for (int i = 0; i < subjects.length; i++) {
                    pstmt.setString(2, subjects[i]);
                    pstmt.setInt(3, 100); // Example total marks
                    pstmt.setInt(4, 35);  // Example passing marks
                    pstmt.setInt(5, Integer.parseInt(marks[i]));
                    pstmt.executeUpdate();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("Error inserting data.");
            } finally {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
