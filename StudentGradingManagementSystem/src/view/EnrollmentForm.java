
package view;

import controller.EnrollmentController;
import model.Enrollment;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class EnrollmentForm extends JFrame {

    private JTextField idField, studentIdField, courseIdField;
    private JTable table;
    private DefaultTableModel tableModel;
    private EnrollmentController controller;

    public EnrollmentForm() {
        controller = new EnrollmentController();

        setTitle("Enrollment Management");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        idField = new JTextField();
        idField.setEditable(false);
        studentIdField = new JTextField();
        courseIdField = new JTextField();

        form.add(new JLabel("Enrollment ID:"));
        form.add(idField);
        form.add(new JLabel("Student ID:"));
        form.add(studentIdField);
        form.add(new JLabel("Course ID:"));
        form.add(courseIdField);

        JButton addButton = new JButton("Enroll Student");
        JButton deleteButton = new JButton("Delete Enrollment");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"Enrollment ID", "Student ID", "Course ID"}, 0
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
                addEnrollment();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteEnrollment();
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
                    studentIdField.setText(tableModel.getValueAt(row, 1).toString());
                    courseIdField.setText(tableModel.getValueAt(row, 2).toString());
                }
            }
        });

        loadEnrollments();
    }

    private void addEnrollment() {
        try {
            int studentId = Integer.parseInt(studentIdField.getText().trim());
            int courseId = Integer.parseInt(courseIdField.getText().trim());

            Enrollment enrollment = new Enrollment(0, studentId, courseId);

            if (controller.addEnrollment(enrollment)) {
                JOptionPane.showMessageDialog(this, "Student enrolled successfully.");
                loadEnrollments();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Enrollment failed. Check that both IDs exist and the student is not already enrolled.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric student and course IDs.");
        }
    }

    private void deleteEnrollment() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an enrollment first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this, "Delete this enrollment?", "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteEnrollment(Integer.parseInt(idField.getText()))) {
                JOptionPane.showMessageDialog(this, "Enrollment deleted.");
                loadEnrollments();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not delete enrollment. Delete its grade first, if one exists.");
            }
        }
    }

    private void loadEnrollments() {
        tableModel.setRowCount(0);
        ArrayList<Enrollment> enrollments = controller.getAllEnrollments();

        for (Enrollment e : enrollments) {
            tableModel.addRow(new Object[]{
                e.getEnrollmentId(), e.getStudentId(), e.getCourseId()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        studentIdField.setText("");
        courseIdField.setText("");
        table.clearSelection();
    }
}
