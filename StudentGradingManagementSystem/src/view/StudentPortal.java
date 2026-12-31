
package view;

import model.User;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


import database.DBConnection;

public class StudentPortal extends JFrame {

    private User user;
    private JTable table;
    private DefaultTableModel model;

    public StudentPortal(User user) {

        this.user = user;

        setTitle("Student Portal");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "STUDENT PORTAL - " + user.getUsername(),
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        String[] columns = {
            "Course Code",
            "Course Name",
            "Marks",
            "Grade"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refreshButton = new JButton("Refresh Results");
        JButton logoutButton = new JButton("Logout");

        JPanel buttons = new JPanel();

        buttons.add(refreshButton);
        buttons.add(logoutButton);

        refreshButton.addActionListener(e -> loadResults());

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        loadResults();
    }

    private void loadResults() {

        model.setRowCount(0);

        String sql =
                "SELECT c.course_code, c.course_name, "
                + "g.marks, "
                + "CASE "
                + "WHEN g.marks >= 80 THEN 'A' "
                + "WHEN g.marks >= 70 THEN 'B' "
                + "WHEN g.marks >= 60 THEN 'C' "
                + "WHEN g.marks >= 50 THEN 'D' "
                + "ELSE 'F' END AS grade "
                + "FROM students s "
                + "JOIN enrollments e ON s.student_id = e.student_id "
                + "JOIN courses c ON e.course_id = c.course_id "
                + "JOIN grades g ON e.enrollment_id = g.enrollment_id "
                + "WHERE s.student_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed.");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, user.getStudentId());

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Object[] row = {
                            rs.getString("course_code"),
                            rs.getString("course_name"),
                            rs.getDouble("marks"),
                            rs.getString("grade")
                        };

                        model.addRow(row);
                    }
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load student results: " + e.getMessage()
            );
        }
    }
}
