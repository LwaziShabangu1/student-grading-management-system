
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Student and Grading Management System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(35, 55, 85));
        header.setPreferredSize(new Dimension(900, 100));

        JLabel title = new JLabel(
            "STUDENT AND GRADING MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitle = new JLabel(
            "Welcome to the Management Dashboard",
            SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        header.add(title);
        header.add(subtitle);

        // Menu
        JPanel menu = new JPanel(new GridLayout(4, 2, 20, 20));

        menu.setBorder(
            BorderFactory.createEmptyBorder(40, 100, 40, 100)
        );

        menu.setBackground(new Color(240, 244, 248));

        JButton studentButton =
            createButton("Manage Students");

        JButton courseButton =
            createButton("Manage Courses");

        JButton enrollmentButton =
            createButton("Manage Enrollments");

        JButton gradeButton =
            createButton("Manage Grades");

        JButton searchButton =
            createButton("Search Students");

        JButton reportButton =
            createButton("View Reports");

        JButton accountButton =
            createButton("Create Student Account");

        // Add buttons
        menu.add(studentButton);
        menu.add(courseButton);
        menu.add(enrollmentButton);
        menu.add(gradeButton);
        menu.add(searchButton);
        menu.add(reportButton);
        menu.add(accountButton);

        // Manage Students
        studentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new StudentForm().setVisible(true);
            }
        });

        // Manage Courses
        courseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CourseForm().setVisible(true);
            }
        });

        // Manage Enrollments
        enrollmentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new EnrollmentForm().setVisible(true);
            }
        });

        // Manage Grades
        gradeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new GradeForm().setVisible(true);
            }
        });

        // Search Students
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new StudentSearch().setVisible(true);
            }
        });

        // View Reports
        reportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ReportForm().setVisible(true);
            }
        });

        // Create Student Account
        accountButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new StudentRegistrationForm().setVisible(true);
            }
        });

        // Footer
        JLabel footer = new JLabel(
            "Student and Grading Management System",
            SwingConstants.CENTER
        );

        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 10, 0)
        );

        add(header, BorderLayout.NORTH);
        add(menu, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(new Color(52, 85, 125));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        return button;
    }
}
