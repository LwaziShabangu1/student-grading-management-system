
package view;

import controller.UserController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class StudentRegistrationForm extends JFrame {

    private JComboBox<String> studentCombo;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public StudentRegistrationForm() {

        setTitle("Create Student Account");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "CREATE STUDENT LOGIN ACCOUNT",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        form.add(new JLabel("Select Student:"));

        studentCombo = new JComboBox<String>();
        form.add(studentCombo);

        form.add(new JLabel("Username:"));

        usernameField = new JTextField();
        form.add(usernameField);

        form.add(new JLabel("Password:"));

        passwordField = new JPasswordField();
        form.add(passwordField);

        JButton createButton = new JButton("Create Account");
        JButton closeButton = new JButton("Close");

        JPanel buttons = new JPanel();
        buttons.add(createButton);
        buttons.add(closeButton);

        createButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                createAccount();
            }
        });

        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        add(heading, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        loadStudents();
    }

    private void loadStudents() {

        studentCombo.removeAllItems();

        String sql = "SELECT student_id, first_name, last_name "
                + "FROM students ORDER BY first_name";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed.");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String item = rs.getInt("student_id")
                            + " - "
                            + rs.getString("first_name")
                            + " "
                            + rs.getString("last_name");

                    studentCombo.addItem(item);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void createAccount() {

        if (studentCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Please register a student first.");
            return;
        }

        String selected = studentCombo.getSelectedItem().toString();

        int studentId = Integer.parseInt(
                selected.substring(0, selected.indexOf(" - "))
        );

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please complete all fields.");
            return;
        }

        UserController controller = new UserController();

        boolean success = controller.createUser(
                username,
                password,
                "STUDENT",
                studentId
        );

        java.util.Arrays.fill(password, ' ');

        if (success) {

            JOptionPane.showMessageDialog(this,
                    "Student account created successfully!");

            usernameField.setText("");
            passwordField.setText("");

            loadStudents();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Could not create account. Check whether the "
                    + "username or student account already exists.");
        }
    }
}
