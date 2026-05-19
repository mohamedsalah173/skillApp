package models;

import java.util.*;

public class UserProgress {
    private int progressId;
    private int userId;
    private int skillId;
    private int currentLevel;
    private int completedMaterials;
    private Date enrollmentDate;
    private Date lastActivityDate;
    private double overallProgress; // 0-100%

    public UserProgress() {}

    public UserProgress(int userId, int skillId) {
        this.userId = userId;
        this.skillId = skillId;
        this.currentLevel = 1; // Start at level 1
        this.completedMaterials = 0;
        this.enrollmentDate = new Date();
        this.lastActivityDate = new Date();
        this.overallProgress = 0.0;
    }

    // Getters and Setters
    public int getProgressId() {
        return progressId;
    }

    public void setProgressId(int progressId) {
        this.progressId = progressId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSkillId() {
        return skillId;
    }

    public void setSkillId(int skillId) {
        this.skillId = skillId;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public int getCompletedMaterials() {
        return completedMaterials;
    }

    public void setCompletedMaterials(int completedMaterials) {
        this.completedMaterials = completedMaterials;
    }

    public void incrementCompletedMaterials() {
        this.completedMaterials++;
        this.lastActivityDate = new Date();
    }

    public Date getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Date getLastActivityDate() {
        return lastActivityDate;
    }

    public void setLastActivityDate(Date lastActivityDate) {
        this.lastActivityDate = lastActivityDate;
    }

    public double getOverallProgress() {
        return overallProgress;
    }

    public void setOverallProgress(double overallProgress) {
        this.overallProgress = Math.min(100, overallProgress); // Cap at 100%
    }

    public void updateProgress(double increment) {
        this.overallProgress = Math.min(100, overallProgress + increment);
        this.lastActivityDate = new Date();
    }

    @Override
    public String toString() {
        return "UserProgress{" +
                "progressId=" + progressId +
                ", userId=" + userId +
                ", skillId=" + skillId +
                ", currentLevel=" + currentLevel +
                ", completedMaterials=" + completedMaterials +
                ", overallProgress=" + String.format("%.2f", overallProgress) + "%" +
                '}';
    }
}

