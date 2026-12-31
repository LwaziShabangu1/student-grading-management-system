
package controller;

import database.DBConnection;
import model.Enrollment;
import java.sql.*;
import java.util.ArrayList;

public class EnrollmentController {

    // Enroll a student in a course
    public boolean addEnrollment(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments "
                   + "(student_id, course_id) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, enrollment.getStudentId());
            ps.setInt(2, enrollment.getCourseId());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Enrollment failed. "
                    + "Check the student and course IDs.");
            e.printStackTrace();
            return false;
        }
    }

    // Get all enrollments
    public ArrayList<Enrollment> getAllEnrollments() {
        ArrayList<Enrollment> enrollments =
                new ArrayList<Enrollment>();

        String sql = "SELECT * FROM enrollments";

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Enrollment enrollment = new Enrollment(
                    rs.getInt("enrollment_id"),
                    rs.getInt("student_id"),
                    rs.getInt("course_id")
                );

                enrollments.add(enrollment);
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return enrollments;
    }

    // Delete an enrollment
    public boolean deleteEnrollment(int enrollmentId) {
        String sql = "DELETE FROM enrollments "
                   + "WHERE enrollment_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, enrollmentId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Could not delete enrollment. "
                    + "Check whether a grade exists for it.");
            e.printStackTrace();
            return false;
        }
    }
}
