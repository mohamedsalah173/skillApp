package models;

public class Skill {
    private int skillId;
    private String skillName;
    private String description;
    private String category;
    private int totalLevels;

    public Skill() {}

    public Skill(String skillName, String description, String category, int totalLevels) {
        this.skillName = skillName;
        this.description = description;
        this.category = category;
        this.totalLevels = totalLevels;
    }

    // Getters and Setters
    public int getSkillId() {
        return skillId;
    }

    public void setSkillId(int skillId) {
        this.skillId = skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTotalLevels() {
        return totalLevels;
    }

    public void setTotalLevels(int totalLevels) {
        this.totalLevels = totalLevels;
    }

    @Override
    public String toString() {
        return "Skill{" +
                "skillId=" + skillId +
                ", skillName='" + skillName + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", totalLevels=" + totalLevels +
                '}';
    }
}

