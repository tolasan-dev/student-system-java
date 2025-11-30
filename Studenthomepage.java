package Studentsystem.com;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class Studenthomepage extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea txtRollNumber;
    private JTextArea txtName;
    private JTextArea txtBranchName;
    private JTextArea txtGender;
    private ConnectingDatabase dbConnection;  // Use the ConnectingDatabase class

    public Studenthomepage() {
        // Initialize the database connection

        dbConnection = new ConnectingDatabase();

        // Frame setup
        setTitle("Student Results");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Header label
        JLabel headerLabel = new JLabel("Search");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setForeground(new Color(40, 40, 40));
        headerLabel.setBounds(10, 15, 200, 50);
        add(headerLabel);

        // Search field
        JTextField txtSearch = new JTextField();
        txtSearch.setBounds(70, 30, 100, 25);
        add(txtSearch);

        // Search button
        JButton btnSearch = new JButton("Search");
        btnSearch.setForeground(Color.darkGray);
        btnSearch.setBackground(Color.cyan);
        btnSearch.setBounds(200, 30, 80, 25);
        add(btnSearch);

        // Student Details Panel
        JPanel detailPanel = new JPanel();
        detailPanel.setBounds(10, 70, 960, 100);
        detailPanel.setLayout(new GridLayout(2, 2, 10, 10));
        detailPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        JLabel lblRollNumber = new JLabel("Roll Number:");
        JLabel lblName = new JLabel("Name:");
        JLabel lblBranchName = new JLabel("Branch Name:");
        JLabel lblGender = new JLabel("Gender:");

        txtRollNumber = new JTextArea();
        txtRollNumber.setEditable(false);
        txtName = new JTextArea();
        txtName.setEditable(false);
        txtBranchName = new JTextArea();
        txtBranchName.setEditable(false);
        txtGender = new JTextArea();
        txtGender.setEditable(false);

        detailPanel.add(lblRollNumber);
        detailPanel.add(txtRollNumber);
        detailPanel.add(lblName);
        detailPanel.add(txtName);
        detailPanel.add(lblBranchName);
        detailPanel.add(txtBranchName);
        detailPanel.add(lblGender);
        detailPanel.add(txtGender);

        add(detailPanel);

        // Table setup
        String[] columnNames = {
                "Math Grade", "Khmer Grade", "Physics Grade",
                "Biology Grade", "English Grade", "History Grade",
                "Total Marks", "Grade"
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(10, 180, 960, 500);
        add(tableScrollPane);

        // Back button
        JButton backButton = new JButton("Back");
        backButton.setBounds(10, 700, 80, 25);
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(new Color(190, 133, 255));
        add(backButton);

        // Search button action listener
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rollNumber = txtSearch.getText().trim();
                if (!rollNumber.isEmpty()) {
                    searchStudent(rollNumber);
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter a roll number.");
                }
            }
        });

        // Back button action listener
        backButton.addActionListener(e -> {
            HomePage homePage = new HomePage();
            homePage.setVisible(true);
            dispose(); // Close the current window
        });

        // Window listener to close database connection when exiting
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                dbConnection.closeConnection();
            }
        });
    }

    private void searchStudent(String rollNumber) {
        ResultSet resultSet = dbConnection.getStudentDetails(rollNumber);
        try {
            if (resultSet.next()) {
                // Set student details
                txtRollNumber.setText(resultSet.getString("roll_number"));
                txtName.setText(resultSet.getString("name"));
                txtBranchName.setText(resultSet.getString("branch_name"));
                txtGender.setText(resultSet.getString("gender"));

                // Clear the table before inserting new data
                tableModel.setRowCount(0);

                // Assuming these columns exist in your database table
                Object[] row = {
                        resultSet.getString("math_grade"),
                        resultSet.getString("khmer_grade"),
                        resultSet.getString("physics_grade"),
                        resultSet.getString("biology_grade"),
                        resultSet.getString("english_grade"),
                        resultSet.getString("history_grade"),
                        resultSet.getString("total_marks"),
                        resultSet.getString("grade")
                };
                tableModel.addRow(row);

            } else {
                JOptionPane.showMessageDialog(this, "Student not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Studenthomepage().setVisible(true));
    }
}


