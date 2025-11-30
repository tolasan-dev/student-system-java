package Studentsystem.com;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AllStudentResult extends JFrame {


    public AllStudentResult () {
        // Set up the frame
        setTitle("Register");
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
        allStudentsResultButton.setBackground(new Color(179, 94, 255));
        allStudentsResultButton.setForeground(Color.white);
        leftPanel.add(allStudentsResultButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(20, 500, 160, 30);
        logoutButton.setForeground(Color.white);
        logoutButton.setBackground(new Color(173, 108, 255));
        leftPanel.add(logoutButton);

        // Right Panel (pright)
        JPanel pright = new JPanel();
        pright.setLayout(null);  // No layout manager
        pright.setBounds(200, 0, 600, 600);  // Position and size of the right panel
        pright.setBackground(new Color(167, 96, 255, 250));  // Set the background color of the right panel

        // Adding a title label to the right panel
        JLabel lblTitle = new JLabel("Student Management ");
        lblTitle.setBounds(200, 10, 280, 20);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(Color.white);
        pright.add(lblTitle);

        // Define String [] assing to Table
        String [] columnNames = {"Roll","Math","Khmer","Physics","Biology","Chemistry","English"};

        // define Object to

        Object[][] data = {};

        JTable studentTable = new JTable(data,columnNames);

        // Create a scroll pane to contain the table

        studentTable.getTableHeader().setBackground(new Color(179, 94, 255));
        studentTable.getTableHeader().setForeground(new Color(40, 40, 40));

        // Create a scroll pane to contain the table
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBounds(10, 50, 570, 500);  // Position and size of the scroll pane


        // Add the scroll pane to the right panel
        pright.add(scrollPane);

        add(leftPanel);
        add(pright);


        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                StudentLogin stlogin = new StudentLogin();
                stlogin.setVisible(true);
                dispose(); // Close the current window

            }
        });


        insertNewResultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InsertNewResult insertNewResult = new InsertNewResult();
                insertNewResult.setVisible(true);

                dispose(); // it close window frame when click button
            }
        });

        registeredStudentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RegisterStudent registerStudent = new RegisterStudent();
                registerStudent.setVisible(true);
                dispose();
            }
        });


        registeredStudentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RegisterStudent registerStudent = new RegisterStudent();
                registerStudent.setVisible(true);
            }
        });




    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            (new AllStudentResult()).setVisible(true);
        });
    }
}
