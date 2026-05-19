package services;

import models.*;
import database.DatabaseManager;
import java.sql.*;
import java.util.*;

public class SkillService {
    private DatabaseManager dbManager;

    public SkillService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Get all available skills
     */
    public List<Skill> getAllSkills() {
        List<Skill> skills = new ArrayList<>();
        try {
            String query = "SELECT * FROM skills";
            try (Statement stmt = dbManager.getConnection().createStatement()) {
                ResultSet rs = stmt.executeQuery(query);
                while (rs.next()) {
                    Skill skill = new Skill();
                    skill.setSkillId(rs.getInt("skillId"));
                    skill.setSkillName(rs.getString("skillName"));
                    skill.setDescription(rs.getString("description"));
                    skill.setCategory(rs.getString("category"));
                    skill.setTotalLevels(rs.getInt("totalLevels"));
                    skills.add(skill);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving skills: " + e.getMessage());
        }
        return skills;
    }

    /**
     * Get skill by ID
     */
    public Skill getSkillById(int skillId) {
        try {
            String query = "SELECT * FROM skills WHERE skillId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, skillId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    Skill skill = new Skill();
                    skill.setSkillId(rs.getInt("skillId"));
                    skill.setSkillName(rs.getString("skillName"));
                    skill.setDescription(rs.getString("description"));
                    skill.setCategory(rs.getString("category"));
                    skill.setTotalLevels(rs.getInt("totalLevels"));
                    return skill;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving skill: " + e.getMessage());
        }
        return null;
    }

    /**
     * Add a new skill
     */
    public boolean addSkill(String skillName, String description, String category, int totalLevels) {
        try {
            String query = "INSERT INTO skills (skillName, description, category, totalLevels) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setString(1, skillName);
                ps.setString(2, description);
                ps.setString(3, category);
                ps.setInt(4, totalLevels);
                ps.executeUpdate();
                System.out.println("✓ Skill added successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error adding skill: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all levels for a skill
     */
    public List<SkillLevel> getSkillLevels(int skillId) {
        List<SkillLevel> levels = new ArrayList<>();
        try {
            String query = "SELECT * FROM skillLevels WHERE skillId = ? ORDER BY levelNumber";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, skillId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    SkillLevel level = new SkillLevel();
                    level.setLevelId(rs.getInt("levelId"));
                    level.setSkillId(rs.getInt("skillId"));
                    level.setLevelNumber(rs.getInt("levelNumber"));
                    level.setLevelName(rs.getString("levelName"));
                    level.setDescription(rs.getString("description"));
                    levels.add(level);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving skill levels: " + e.getMessage());
        }
        return levels;
    }

    /**
     * Get a specific skill level
     */
    public SkillLevel getSkillLevel(int levelId) {
        try {
            String query = "SELECT * FROM skillLevels WHERE levelId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    SkillLevel level = new SkillLevel();
                    level.setLevelId(rs.getInt("levelId"));
                    level.setSkillId(rs.getInt("skillId"));
                    level.setLevelNumber(rs.getInt("levelNumber"));
                    level.setLevelName(rs.getString("levelName"));
                    level.setDescription(rs.getString("description"));
                    return level;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving skill level: " + e.getMessage());
        }
        return null;
    }

    /**
     * Add skill level
     */
    public boolean addSkillLevel(int skillId, int levelNumber, String levelName, String description) {
        try {
            String query = "INSERT INTO skillLevels (skillId, levelNumber, levelName, description) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, skillId);
                ps.setInt(2, levelNumber);
                ps.setString(3, levelName);
                ps.setString(4, description);
                ps.executeUpdate();
                System.out.println("✓ Skill level added successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error adding skill level: " + e.getMessage());
            return false;
        }
    }

    /**
     * Enroll user in a skill
     */
    public boolean enrollUserInSkill(int userId, int skillId) {
        try {
            // Check if already enrolled
            String checkQuery = "SELECT COUNT(*) FROM userProgress WHERE userId = ? AND skillId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(checkQuery)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println("! User already enrolled in this skill.");
                    return false;
                }
            }

            // Create user progress record
            String insertQuery = "INSERT INTO userProgress (userId, skillId, currentLevel, overallProgress) VALUES (?, ?, 1, 0)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(insertQuery)) {
                ps.setInt(1, userId);
                ps.setInt(2, skillId);
                ps.executeUpdate();
                System.out.println("✓ User enrolled in skill successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error enrolling user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get user's enrolled skills
     */
    public List<Skill> getUserEnrolledSkills(int userId) {
        List<Skill> skills = new ArrayList<>();
        try {
            String query = "SELECT s.* FROM skills s INNER JOIN userProgress up ON s.skillId = up.skillId WHERE up.userId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    Skill skill = new Skill();
                    skill.setSkillId(rs.getInt("skillId"));
                    skill.setSkillName(rs.getString("skillName"));
                    skill.setDescription(rs.getString("description"));
                    skill.setCategory(rs.getString("category"));
                    skill.setTotalLevels(rs.getInt("totalLevels"));
                    skills.add(skill);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving enrolled skills: " + e.getMessage());
        }
        return skills;
    }
}

