
package controller;

import database.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import java.util.Base64;

public class UserController {

    // Creates a new administrator or student account
    public boolean createUser(String username, char[] password,
                              String role, Integer studentId) {

        if (username == null || username.trim().isEmpty()
                || password == null || password.length == 0) {
            return false;
        }

        if (!"ADMIN".equals(role) && !"STUDENT".equals(role)) {
            return false;
        }

        if ("STUDENT".equals(role) && studentId == null) {
            return false;
        }

        try {
            String salt = generateSalt();
            String hash = hashPassword(password, salt);

            String sql = "INSERT INTO users "
                    + "(username, password_hash, password_salt, role, student_id) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    return false;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, username.trim());
                    ps.setString(2, hash);
                    ps.setString(3, salt);
                    ps.setString(4, role);

                    if (studentId == null) {
                        ps.setNull(5, java.sql.Types.INTEGER);
                    } else {
                        ps.setInt(5, studentId);
                    }

                    return ps.executeUpdate() > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Authenticates an account
    public User login(String username, char[] password) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username.trim());

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String storedHash = rs.getString("password_hash");
                        String storedSalt = rs.getString("password_salt");

                        String enteredHash =
                                hashPassword(password, storedSalt);

                        if (storedHash.equals(enteredHash)) {

                            User user = new User();

                            user.setUserId(rs.getInt("user_id"));
                            user.setUsername(rs.getString("username"));
                            user.setPasswordHash(storedHash);
                            user.setPasswordSalt(storedSalt);
                            user.setRole(rs.getString("role"));

                            int id = rs.getInt("student_id");

                            if (rs.wasNull()) {
                                user.setStudentId(0);
                            } else {
                                user.setStudentId(id);
                            }

                            return user;
                        }
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Generates a random salt
    private String generateSalt() throws Exception {

        byte[] salt = new byte[16];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    // Hashes the password using PBKDF2
    private String hashPassword(char[] password, String salt)
            throws Exception {

        byte[] saltBytes = Base64.getDecoder().decode(salt);

        KeySpec spec = new PBEKeySpec(
                password,
                saltBytes,
                10000,
                256
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(hash);
    }
}
