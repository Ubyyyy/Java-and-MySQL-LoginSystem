package service;

import database.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthService {

    // REGISTER
    public boolean register(String username, String password) {

        String hashedPassword =
                BCrypt.hashpw(password, BCrypt.gensalt());

        String sql =
                "INSERT INTO users(username, password) VALUES (?, ?)";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setString(1, username);
            stmt.setString(2, hashedPassword);

            stmt.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Register error: " + e.getMessage()
            );

            return false;
        }
    }

    // LOGIN
    public boolean login(String username, String password) {

        String sql =
                "SELECT * FROM users WHERE username = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String storedHash =
                        rs.getString("password");

                return BCrypt.checkpw(
                        password,
                        storedHash
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Login error: " + e.getMessage()
            );
        }

        return false;
    }
}