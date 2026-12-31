
package view;

import controller.StudentController;
import model.Student;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentForm extends JFrame {

    private JTextField idField, firstNameField, lastNameField, emailField;
    private JTable table;
    private DefaultTableModel tableModel;
    private StudentController controller;

    public StudentForm() {
        controller = new StudentController();

        setTitle("Student Management");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        idField = new JTextField();
        idField.setEditable(false);
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();

        form.add(new JLabel("Student ID:"));
        form.add(idField);
        form.add(new JLabel("First Name:"));
        form.add(firstNameField);
        form.add(new JLabel("Last Name:"));
        form.add(lastNameField);
        form.add(new JLabel("Email:"));
        form.add(emailField);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "First Name", "Last Name", "Email"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateStudent();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteStudent();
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
                    firstNameField.setText(tableModel.getValueAt(row, 1).toString());
                    lastNameField.setText(tableModel.getValueAt(row, 2).toString());
                    emailField.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        loadStudents();
    }

    private void addStudent() {
        if (firstNameField.getText().trim().isEmpty()
                || lastNameField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        Student student = new Student(
            0,
            firstNameField.getText().trim(),
            lastNameField.getText().trim(),
            emailField.getText().trim()
        );

        if (controller.addStudent(student)) {
            JOptionPane.showMessageDialog(this, "Student added successfully.");
            loadStudents();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Could not add student. Check the email address.");
        }
    }

    private void updateStudent() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a student first.");
            return;
        }

        Student student = new Student(
            Integer.parseInt(idField.getText()),
            firstNameField.getText().trim(),
            lastNameField.getText().trim(),
            emailField.getText().trim()
        );

        if (controller.updateStudent(student)) {
            JOptionPane.showMessageDialog(this, "Student updated successfully.");
            loadStudents();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Could not update student.");
        }
    }

    private void deleteStudent() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a student first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this, "Delete this student?", "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteStudent(Integer.parseInt(idField.getText()))) {
                JOptionPane.showMessageDialog(this, "Student deleted.");
                loadStudents();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not delete student. Existing enrollments may prevent deletion.");
            }
        }
    }

    private void loadStudents() {
        tableModel.setRowCount(0);
        ArrayList<Student> students = controller.getAllStudents();

        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getStudentId(), s.getFirstName(),
                s.getLastName(), s.getEmail()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        table.clearSelection();
    }
}
