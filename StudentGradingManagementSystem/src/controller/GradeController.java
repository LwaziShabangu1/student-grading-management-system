
package controller;

import database.DBConnection;
import model.Grade;
import java.sql.*;
import java.util.ArrayList;

public class GradeController {

    // Add a grade
    public boolean addGrade(Grade grade) {

        if (grade.getMarks() < 0 || grade.getMarks() > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return false;
        }

        String sql = "INSERT INTO grades "
                   + "(enrollment_id, marks) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, grade.getEnrollmentId());
            ps.setDouble(2, grade.getMarks());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all grades
    public ArrayList<Grade> getAllGrades() {
        ArrayList<Grade> grades = new ArrayList<Grade>();

        String sql = "SELECT * FROM grades";

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Grade grade = new Grade(
                    rs.getInt("grade_id"),
                    rs.getInt("enrollment_id"),
                    rs.getDouble("marks")
                );

                grades.add(grade);
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return grades;
    }

    // Update a grade
    public boolean updateGrade(Grade grade) {

        if (grade.getMarks() < 0 || grade.getMarks() > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return false;
        }

        String sql = "UPDATE grades SET enrollment_id=?, "
                   + "marks=? WHERE grade_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, grade.getEnrollmentId());
            ps.setDouble(2, grade.getMarks());
            ps.setInt(3, grade.getGradeId());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete a grade
    public boolean deleteGrade(int gradeId) {
        String sql = "DELETE FROM grades WHERE grade_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, gradeId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
