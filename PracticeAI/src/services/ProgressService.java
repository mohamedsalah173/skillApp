package services;

import models.*;
import database.DatabaseManager;
import java.sql.*;
import java.util.*;

public class ProgressService {
    private DatabaseManager dbManager;

    public ProgressService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Get user progress for a skill
     */
    public UserProgress getUserProgress(int userId, int skillId) {
        try {
            String query = "SELECT * FROM userProgress WHERE userId = ? AND skillId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    UserProgress progress = new UserProgress();
                    progress.setProgressId(rs.getInt("progressId"));
                    progress.setUserId(rs.getInt("userId"));
                    progress.setSkillId(rs.getInt("skillId"));
                    progress.setCurrentLevel(rs.getInt("currentLevel"));
                    progress.setCompletedMaterials(rs.getInt("completedMaterials"));
                    progress.setEnrollmentDate(rs.getTimestamp("enrollmentDate"));
                    progress.setLastActivityDate(rs.getTimestamp("lastActivityDate"));
                    progress.setOverallProgress(rs.getDouble("overallProgress"));
                    return progress;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving progress: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all user progress
     */
    public List<UserProgress> getAllUserProgress(int userId) {
        List<UserProgress> progressList = new ArrayList<>();
        try {
            String query = "SELECT * FROM userProgress WHERE userId = ? ORDER BY lastActivityDate DESC";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    UserProgress progress = new UserProgress();
                    progress.setProgressId(rs.getInt("progressId"));
                    progress.setUserId(rs.getInt("userId"));
                    progress.setSkillId(rs.getInt("skillId"));
                    progress.setCurrentLevel(rs.getInt("currentLevel"));
                    progress.setCompletedMaterials(rs.getInt("completedMaterials"));
                    progress.setEnrollmentDate(rs.getTimestamp("enrollmentDate"));
                    progress.setLastActivityDate(rs.getTimestamp("lastActivityDate"));
                    progress.setOverallProgress(rs.getDouble("overallProgress"));
                    progressList.add(progress);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving progress: " + e.getMessage());
        }
        return progressList;
    }

    /**
     * Update progress after completing material
     */
    public boolean updateProgressAfterMaterial(int userId, int skillId, double progressIncrement) {
        try {
            String query = "UPDATE userProgress SET completedMaterials = completedMaterials + 1, overallProgress = overallProgress + ?, lastActivityDate = CURRENT_TIMESTAMP WHERE userId = ? AND skillId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setDouble(1, progressIncrement);
                ps.setInt(2, userId);
                ps.setInt(3, skillId);
                int rowsUpdated = ps.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("✓ Progress updated!");
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error updating progress: " + e.getMessage());
        }
        return false;
    }

    /**
     * Advance user to next level (only if quiz is passed)
     */
    public boolean promoteToNextLevel(int userId, int skillId, int totalLevels) {
        try {
            UserProgress progress = getUserProgress(userId, skillId);
            if (progress != null && progress.getCurrentLevel() < totalLevels) {
                String query = "UPDATE userProgress SET currentLevel = currentLevel + 1, overallProgress = ?, lastActivityDate = CURRENT_TIMESTAMP WHERE userId = ? AND skillId = ?";
                try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                    ps.setDouble(1, Math.min(100, progress.getOverallProgress() + 20)); // Increment progress by 20%
                    ps.setInt(2, userId);
                    ps.setInt(3, skillId);
                    int rowsUpdated = ps.executeUpdate();
                    if (rowsUpdated > 0) {
                        System.out.println("✓ User promoted to level " + (progress.getCurrentLevel() + 1) + "!");
                        return true;
                    }
                }
            } else if (progress != null && progress.getCurrentLevel() >= totalLevels) {
                System.out.println("! User has already completed all levels!");
            }
        } catch (SQLException e) {
            System.out.println("✗ Error promoting user: " + e.getMessage());
        }
        return false;
    }

    /**
     * Get skill completion percentage for user
     */
    public double getSkillCompletionPercentage(int userId, int skillId) {
        UserProgress progress = getUserProgress(userId, skillId);
        if (progress != null) {
            return progress.getOverallProgress();
        }
        return 0.0;
    }

    /**
     * Generate progress report for user and skill
     */
    public void generateProgressReport(int userId, int skillId) {
        try {
            UserProgress progress = getUserProgress(userId, skillId);
            System.out.println("\n========== PROGRESS REPORT ==========");
            System.out.println("User ID: " + userId);
            System.out.println("Skill ID: " + skillId);
            System.out.println("Current Level: " + progress.getCurrentLevel());
            System.out.println("Completed Materials: " + progress.getCompletedMaterials());
            System.out.println("Overall Progress: " + String.format("%.2f", progress.getOverallProgress()) + "%");
            System.out.println("Enrolled Since: " + progress.getEnrollmentDate());
            System.out.println("Last Activity: " + progress.getLastActivityDate());
            System.out.println("=====================================\n");
        } catch (Exception e) {
            System.out.println("✗ Error generating report: " + e.getMessage());
        }
    }
}

