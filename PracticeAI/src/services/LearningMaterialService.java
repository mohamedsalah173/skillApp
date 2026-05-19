package services;

import models.*;
import database.DatabaseManager;
import java.sql.*;
import java.util.*;

public class LearningMaterialService {
    private DatabaseManager dbManager;

    public LearningMaterialService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Get all materials for a skill level
     */
    public List<LearningMaterial> getMaterialsForLevel(int levelId) {
        List<LearningMaterial> materials = new ArrayList<>();
        try {
            String query = "SELECT * FROM learningMaterials WHERE levelId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    LearningMaterial material = new LearningMaterial();
                    material.setMaterialId(rs.getInt("materialId"));
                    material.setLevelId(rs.getInt("levelId"));
                    material.setTitle(rs.getString("title"));
                    material.setType(rs.getString("type"));
                    material.setContent(rs.getString("content"));
                    material.setUrl(rs.getString("url"));
                    material.setDuration(rs.getInt("duration"));
                    materials.add(material);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving materials: " + e.getMessage());
        }
        return materials;
    }

    /**
     * Get material by ID
     */
    public LearningMaterial getMaterialById(int materialId) {
        try {
            String query = "SELECT * FROM learningMaterials WHERE materialId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, materialId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    LearningMaterial material = new LearningMaterial();
                    material.setMaterialId(rs.getInt("materialId"));
                    material.setLevelId(rs.getInt("levelId"));
                    material.setTitle(rs.getString("title"));
                    material.setType(rs.getString("type"));
                    material.setContent(rs.getString("content"));
                    material.setUrl(rs.getString("url"));
                    material.setDuration(rs.getInt("duration"));
                    return material;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving material: " + e.getMessage());
        }
        return null;
    }

    /**
     * Add new learning material
     */
    public boolean addMaterial(int levelId, String title, String type, String content, String url, int duration) {
        try {
            String query = "INSERT INTO learningMaterials (levelId, title, type, content, url, duration) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ps.setString(2, title);
                ps.setString(3, type);
                ps.setString(4, content);
                ps.setString(5, url);
                ps.setInt(6, duration);
                ps.executeUpdate();
                System.out.println("✓ Material added successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error adding material: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get materials by type (article or video)
     */
    public List<LearningMaterial> getMaterialsByType(int levelId, String type) {
        List<LearningMaterial> materials = new ArrayList<>();
        try {
            String query = "SELECT * FROM learningMaterials WHERE levelId = ? AND type = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ps.setString(2, type);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    LearningMaterial material = new LearningMaterial();
                    material.setMaterialId(rs.getInt("materialId"));
                    material.setLevelId(rs.getInt("levelId"));
                    material.setTitle(rs.getString("title"));
                    material.setType(rs.getString("type"));
                    material.setContent(rs.getString("content"));
                    material.setUrl(rs.getString("url"));
                    material.setDuration(rs.getInt("duration"));
                    materials.add(material);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving materials by type: " + e.getMessage());
        }
        return materials;
    }

    /**
     * Delete material
     */
    public boolean deleteMaterial(int materialId) {
        try {
            String query = "DELETE FROM learningMaterials WHERE materialId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, materialId);
                int rowsDeleted = ps.executeUpdate();
                if (rowsDeleted > 0) {
                    System.out.println("✓ Material deleted successfully!");
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error deleting material: " + e.getMessage());
        }
        return false;
    }
}

