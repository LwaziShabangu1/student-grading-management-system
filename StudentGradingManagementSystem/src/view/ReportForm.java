
package view;

import database.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReportForm extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    public ReportForm() {

        setTitle("Student Grade Reports");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(
            new String[]{
                "Student ID", "Student Name", "Course Code",
                "Course Name", "Marks", "Grade"
            }, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        JButton refreshButton = new JButton("Refresh Reports");

        JPanel topPanel = new JPanel();
        topPanel.add(refreshButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadReports();
            }
        });

        loadReports();
    }

    private void loadReports() {

        tableModel.setRowCount(0);

        String sql =
            "SELECT s.student_id, s.first_name, s.last_name, "
            + "c.course_code, c.course_name, g.marks "
            + "FROM students s "
            + "JOIN enrollments e ON s.student_id = e.student_id "
            + "JOIN courses c ON e.course_id = c.course_id "
            + "JOIN grades g ON e.enrollment_id = g.enrollment_id "
            + "ORDER BY s.student_id";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                    this, "Database connection failed."
                );
                return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                double marks = rs.getDouble("marks");
                String grade;

                if (marks >= 80) {
                    grade = "A";
                } else if (marks >= 70) {
                    grade = "B";
                } else if (marks >= 60) {
                    grade = "C";
                } else if (marks >= 50) {
                    grade = "D";
                } else {
                    grade = "F";
                }

                tableModel.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("first_name") + " "
                        + rs.getString("last_name"),
                    rs.getString("course_code"),
                    rs.getString("course_name"),
                    marks,
                    grade
                });
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to load reports: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
