
package view;

import controller.CourseController;
import model.Course;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CourseForm extends JFrame {

    private JTextField idField, codeField, nameField, creditsField;
    private JTable table;
    private DefaultTableModel tableModel;
    private CourseController controller;

    public CourseForm() {
        controller = new CourseController();

        setTitle("Course Management");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        idField = new JTextField();
        idField.setEditable(false);
        codeField = new JTextField();
        nameField = new JTextField();
        creditsField = new JTextField();

        form.add(new JLabel("Course ID:"));
        form.add(idField);
        form.add(new JLabel("Course Code:"));
        form.add(codeField);
        form.add(new JLabel("Course Name:"));
        form.add(nameField);
        form.add(new JLabel("Credits:"));
        form.add(creditsField);

        JButton addButton = new JButton("Add Course");
        JButton updateButton = new JButton("Update Course");
        JButton deleteButton = new JButton("Delete Course");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Code", "Course Name", "Credits"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCourse();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateCourse();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteCourse();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();

                if (row >= 0) {
                    idField.setText(tableModel.getValueAt(row, 0).toString());
                    codeField.setText(tableModel.getValueAt(row, 1).toString());
                    nameField.setText(tableModel.getValueAt(row, 2).toString());
                    creditsField.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        loadCourses();
    }

    private void addCourse() {
        try {
            if (codeField.getText().trim().isEmpty()
                    || nameField.getText().trim().isEmpty()
                    || creditsField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill in all fields.");
                return;
            }

            int credits = Integer.parseInt(creditsField.getText().trim());

            if (credits <= 0) {
                JOptionPane.showMessageDialog(this, "Credits must be greater than zero.");
                return;
            }

            Course course = new Course(
                0, codeField.getText().trim(),
                nameField.getText().trim(), credits
            );

            if (controller.addCourse(course)) {
                JOptionPane.showMessageDialog(this, "Course added successfully.");
                loadCourses();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Could not add course. Check the course code.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Credits must be a whole number.");
        }
    }

    private void updateCourse() {
        try {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a course first.");
                return;
            }

            int credits = Integer.parseInt(creditsField.getText().trim());

            if (credits <= 0 || codeField.getText().trim().isEmpty()
                    || nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter valid course details.");
                return;
            }

            Course course = new Course(
                Integer.parseInt(idField.getText()),
                codeField.getText().trim(),
                nameField.getText().trim(),
                credits
            );

            if (controller.updateCourse(course)) {
                JOptionPane.showMessageDialog(this, "Course updated.");
                loadCourses();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Could not update course.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Credits must be a whole number.");
        }
    }

    private void deleteCourse() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a course first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this, "Delete this course?", "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteCourse(Integer.parseInt(idField.getText()))) {
                JOptionPane.showMessageDialog(this, "Course deleted.");
                loadCourses();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not delete course. Existing enrollments may prevent deletion.");
            }
        }
    }

    private void loadCourses() {
        tableModel.setRowCount(0);
        ArrayList<Course> courses = controller.getAllCourses();

        for (Course c : courses) {
            tableModel.addRow(new Object[]{
                c.getCourseId(), c.getCourseCode(),
                c.getCourseName(), c.getCredits()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        codeField.setText("");
        nameField.setText("");
        creditsField.setText("");
        table.clearSelection();
    }
}
