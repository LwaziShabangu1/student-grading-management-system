
package studentgradingmanagementsystem;

import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

import database.DBConnection;
import view.LoginForm;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    new LoginForm().setVisible(true);
                }
            });

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Database connection failed!",
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
