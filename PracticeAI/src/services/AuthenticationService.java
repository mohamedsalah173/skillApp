package services;

import models.User;
import database.DatabaseManager;
import java.sql.*;

public class AuthenticationService {
    private DatabaseManager dbManager;

    public AuthenticationService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Register a new user
     */
    public boolean registerUser(String username, String email, String password, String fullName) {
        try {
            // Check if username or email already exists
            if (userExists(username, email)) {
                System.out.println("✗ Username or email already exists!");
                return false;
            }

            String query = "INSERT INTO users (username, email, password, fullName) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, password); // In production, hash this!
                ps.setString(4, fullName);
                ps.executeUpdate();
                System.out.println("✓ User registered successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Registration error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Authenticate user login
     */
    public User loginUser(String username, String password) {
        try {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("userId"));
                    user.setUsername(rs.getString("username"));
                    user.setEmail(rs.getString("email"));
                    user.setFullName(rs.getString("fullName"));
                    System.out.println("✓ Login successful! Welcome " + user.getFullName());
                    return user;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Login error: " + e.getMessage());
        }
        System.out.println("✗ Invalid username or password!");
        return null;
    }

    /**
     * Check if user exists
     */
    private boolean userExists(String username, String email) {
        try {
            String query = "SELECT COUNT(*) FROM users WHERE username = ? OR email = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setString(1, username);
                ps.setString(2, email);
                ResultSet rs = ps.executeQuery();
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error checking user existence: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get user by ID
     */
    public User getUserById(int userId) {
        try {
            String query = "SELECT * FROM users WHERE userId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("userId"));
                    user.setUsername(rs.getString("username"));
                    user.setEmail(rs.getString("email"));
                    user.setFullName(rs.getString("fullName"));
                    return user;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving user: " + e.getMessage());
        }
        return null;
    }
}

