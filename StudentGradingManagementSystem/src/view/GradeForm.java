
package view;

import controller.GradeController;
import model.Grade;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GradeForm extends JFrame {

    private JTextField idField, enrollmentIdField, marksField;
    private JTable table;
    private DefaultTableModel tableModel;
    private GradeController controller;

    public GradeForm() {
        controller = new GradeController();

        setTitle("Grade Management");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        idField = new JTextField();
        idField.setEditable(false);
        enrollmentIdField = new JTextField();
        marksField = new JTextField();

        form.add(new JLabel("Grade ID:"));
        form.add(idField);
        form.add(new JLabel("Enrollment ID:"));
        form.add(enrollmentIdField);
        form.add(new JLabel("Marks (0-100):"));
        form.add(marksField);

        JButton addButton = new JButton("Add Grade");
        JButton updateButton = new JButton("Update Grade");
        JButton deleteButton = new JButton("Delete Grade");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"Grade ID", "Enrollment ID", "Marks", "Grade"}, 0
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
                addGrade();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateGrade();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteGrade();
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
                    enrollmentIdField.setText(tableModel.getValueAt(row, 1).toString());
                    marksField.setText(tableModel.getValueAt(row, 2).toString());
                }
            }
        });

        loadGrades();
    }

    private void addGrade() {
        try {
            int enrollmentId =
                    Integer.parseInt(enrollmentIdField.getText().trim());
            double marks =
                    Double.parseDouble(marksField.getText().trim());

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.");
                return;
            }

            Grade grade = new Grade(0, enrollmentId, marks);

            if (controller.addGrade(grade)) {
                JOptionPane.showMessageDialog(this, "Grade added successfully.");
                loadGrades();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not add grade. Check the enrollment ID. An enrollment can have only one grade.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid enrollment ID and marks.");
        }
    }

    private void updateGrade() {
        try {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a grade first.");
                return;
            }

            int enrollmentId =
                    Integer.parseInt(enrollmentIdField.getText().trim());
            double marks =
                    Double.parseDouble(marksField.getText().trim());

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.");
                return;
            }

            Grade grade = new Grade(
                Integer.parseInt(idField.getText()),
                enrollmentId,
                marks
            );

            if (controller.updateGrade(grade)) {
                JOptionPane.showMessageDialog(this, "Grade updated.");
                loadGrades();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Could not update grade.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid enrollment ID and marks.");
        }
    }

    private void deleteGrade() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a grade first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this, "Delete this grade?", "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteGrade(Integer.parseInt(idField.getText()))) {
                JOptionPane.showMessageDialog(this, "Grade deleted.");
                loadGrades();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete grade.");
            }
        }
    }

    private void loadGrades() {
        tableModel.setRowCount(0);
        ArrayList<Grade> grades = controller.getAllGrades();

        for (Grade g : grades) {
            tableModel.addRow(new Object[]{
                g.getGradeId(),
                g.getEnrollmentId(),
                g.getMarks(),
                g.getGradeLetter()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        enrollmentIdField.setText("");
        marksField.setText("");
        table.clearSelection();
    }
}
