package models;

import java.util.*;

public class LearningPlan {
    private int planId;
    private int userId;
    private int skillId;
    private int levelId;
    private int durationWeeks; // 1 or 2 weeks
    private Date startDate;
    private Date endDate;
    private boolean completed;
    private List<Integer> scheduledMaterials; // List of material IDs

    public LearningPlan() {
        this.scheduledMaterials = new ArrayList<>();
    }

    public LearningPlan(int userId, int skillId, int levelId, int durationWeeks) {
        this();
        this.userId = userId;
        this.skillId = skillId;
        this.levelId = levelId;
        this.durationWeeks = durationWeeks;
        this.startDate = new Date();
        this.completed = false;
        calculateEndDate();
    }

    private void calculateEndDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        calendar.add(Calendar.WEEK_OF_YEAR, durationWeeks);
        this.endDate = calendar.getTime();
    }

    // Getters and Setters
    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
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

    public int getLevelId() {
        return levelId;
    }

    public void setLevelId(int levelId) {
        this.levelId = levelId;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
        calculateEndDate();
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public List<Integer> getScheduledMaterials() {
        return scheduledMaterials;
    }

    public void addScheduledMaterial(int materialId) {
        this.scheduledMaterials.add(materialId);
    }

    @Override
    public String toString() {
        return "LearningPlan{" +
                "planId=" + planId +
                ", userId=" + userId +
                ", skillId=" + skillId +
                ", levelId=" + levelId +
                ", durationWeeks=" + durationWeeks +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", completed=" + completed +
                '}';
    }
}

