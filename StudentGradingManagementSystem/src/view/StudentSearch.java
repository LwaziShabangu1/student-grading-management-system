
package view;

import controller.StudentController;
import algorithms.BinarySearch;
import model.Student;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentSearch extends JFrame {

    private JTextField searchField;
    private JTextArea resultArea;
    private StudentController controller;

    public StudentSearch() {
        controller = new StudentController();

        setTitle("Search Students");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search Student");

        searchPanel.add(new JLabel("Enter Student ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 15));

        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchStudent();
            }
        });
    }

    private void searchStudent() {
        try {
            int studentId = Integer.parseInt(searchField.getText().trim());

            ArrayList<Student> students = controller.getAllStudents();

            // Binary Search requires records sorted by student ID.
            Collections.sort(students, new Comparator<Student>() {
                public int compare(Student a, Student b) {
                    return Integer.compare(
                        a.getStudentId(), b.getStudentId()
                    );
                }
            });

            Student result = BinarySearch.search(students, studentId);

            if (result != null) {
                resultArea.setText(
                    "STUDENT FOUND\n\n"
                    + "Student ID: " + result.getStudentId() + "\n"
                    + "First Name: " + result.getFirstName() + "\n"
                    + "Last Name: " + result.getLastName() + "\n"
                    + "Email: " + result.getEmail()
                );
            } else {
                resultArea.setText("No student found with ID: " + studentId);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid student ID.");
        }
    }
}
