
package view;

import controller.UserController;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginForm() {

        setTitle("Student Grading System - Login");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(35, 55, 85));

        JLabel title = new JLabel(
                "STUDENT GRADING SYSTEM",
                SwingConstants.CENTER
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel subtitle = new JLabel(
                "Please log in to continue",
                SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);

        header.add(title);
        header.add(subtitle);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

        form.add(new JLabel("Username:"));

        usernameField = new JTextField();
        form.add(usernameField);

        form.add(new JLabel("Password:"));

        passwordField = new JPasswordField();
        form.add(passwordField);

        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");

        form.add(loginButton);
        form.add(exitButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        passwordField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
    }

    private void login() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username and password."
            );
            return;
        }

        UserController controller = new UserController();

        User user = controller.login(username, password);

        java.util.Arrays.fill(password, ' ');

        if (user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            return;
        }

        if ("ADMIN".equals(user.getRole())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome Administrator!"
            );

            new Dashboard().setVisible(true);

        } else if ("STUDENT".equals(user.getRole())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome " + user.getUsername() + "!"
            );

            new StudentPortal(user).setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Account role is not recognized."
            );

            return;
        }

        dispose();
    }
}
