package services;

import models.*;
import database.DatabaseManager;
import java.sql.*;
import java.util.*;

public class LearningPlanService {
    private DatabaseManager dbManager;

    public LearningPlanService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Create a learning plan for user
     */
    public int createLearningPlan(int userId, int skillId, int levelId, int durationWeeks, List<Integer> materialIds) {
        try {
            String query = "INSERT INTO learningPlans (userId, skillId, levelId, durationWeeks, completed) VALUES (?, ?, ?, ?, 0)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ps.setInt(3, levelId);
                ps.setInt(4, durationWeeks);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int planId = rs.getInt(1);
                    System.out.println("✓ Learning plan created successfully! Plan ID: " + planId);
                    return planId;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error creating learning plan: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Get learning plan by ID
     */
    public LearningPlan getLearningPlan(int planId) {
        try {
            String query = "SELECT * FROM learningPlans WHERE planId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, planId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    LearningPlan plan = new LearningPlan();
                    plan.setPlanId(rs.getInt("planId"));
                    plan.setUserId(rs.getInt("userId"));
                    plan.setSkillId(rs.getInt("skillId"));
                    plan.setLevelId(rs.getInt("levelId"));
                    plan.setDurationWeeks(rs.getInt("durationWeeks"));
                    plan.setStartDate(rs.getTimestamp("startDate"));
                    plan.setEndDate(rs.getTimestamp("endDate"));
                    plan.setCompleted(rs.getBoolean("completed"));
                    return plan;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving learning plan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get active learning plan for user and skill level
     */
    public LearningPlan getActivePlan(int userId, int skillId, int levelId) {
        try {
            String query = "SELECT * FROM learningPlans WHERE userId = ? AND skillId = ? AND levelId = ? AND completed = 0 LIMIT 1";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ps.setInt(3, levelId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    LearningPlan plan = new LearningPlan();
                    plan.setPlanId(rs.getInt("planId"));
                    plan.setUserId(rs.getInt("userId"));
                    plan.setSkillId(rs.getInt("skillId"));
                    plan.setLevelId(rs.getInt("levelId"));
                    plan.setDurationWeeks(rs.getInt("durationWeeks"));
                    plan.setStartDate(rs.getTimestamp("startDate"));
                    plan.setEndDate(rs.getTimestamp("endDate"));
                    plan.setCompleted(rs.getBoolean("completed"));
                    return plan;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving active plan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all plans for user and skill
     */
    public List<LearningPlan> getUserSkillPlans(int userId, int skillId) {
        List<LearningPlan> plans = new ArrayList<>();
        try {
            String query = "SELECT * FROM learningPlans WHERE userId = ? AND skillId = ? ORDER BY startDate DESC";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    LearningPlan plan = new LearningPlan();
                    plan.setPlanId(rs.getInt("planId"));
                    plan.setUserId(rs.getInt("userId"));
                    plan.setSkillId(rs.getInt("skillId"));
                    plan.setLevelId(rs.getInt("levelId"));
                    plan.setDurationWeeks(rs.getInt("durationWeeks"));
                    plan.setStartDate(rs.getTimestamp("startDate"));
                    plan.setEndDate(rs.getTimestamp("endDate"));
                    plan.setCompleted(rs.getBoolean("completed"));
                    plans.add(plan);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving plans: " + e.getMessage());
        }
        return plans;
    }

    /**
     * Complete a learning plan
     */
    public boolean completeLearningPlan(int planId) {
        try {
            String query = "UPDATE learningPlans SET completed = 1 WHERE planId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, planId);
                int rowsUpdated = ps.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("✓ Learning plan marked as completed!");
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error completing plan: " + e.getMessage());
        }
        return false;
    }

    /**
     * Generate learning schedule (mock implementation)
     */
    public List<String> generateLearningSchedule(int durationWeeks, int totalMaterials) {
        List<String> schedule = new ArrayList<>();
        int materialsPerWeek = Math.max(1, totalMaterials / durationWeeks);
        
        for (int week = 1; week <= durationWeeks; week++) {
            int startDay = (week - 1) * 7 + 1;
            int endDay = week * 7;
            schedule.add("Week " + week + " (Days " + startDay + "-" + endDay + "): Study " + materialsPerWeek + " materials");
        }
        return schedule;
    }
}

