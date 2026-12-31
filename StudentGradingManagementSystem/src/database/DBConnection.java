/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database connection details
    private static final String URL =
        "jdbc:mysql://localhost:3306/student_grading_db";

    private static final String USER = "root";

    private static final String PASSWORD = "";

    // Establish database connection
    public static Connection getConnection() {

        Connection connection = null;

        try {

            // Load MySQL JDBC Driver
            Class.forName("com.mysql.jdbc.Driver");

            // Connect to database
            connection = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
            );

            System.out.println(
                "Database connected successfully!"
            );

        } catch (ClassNotFoundException e) {

            System.out.println("JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

        }

        return connection;
    }
}
