package models;

public class SkillLevel {
    private int levelId;
    private int skillId;
    private int levelNumber;
    private String levelName;
    private String description;

    public SkillLevel() {}

    public SkillLevel(int skillId, int levelNumber, String levelName, String description) {
        this.skillId = skillId;
        this.levelNumber = levelNumber;
        this.levelName = levelName;
        this.description = description;
    }

    // Getters and Setters
    public int getLevelId() {
        return levelId;
    }

    public void setLevelId(int levelId) {
        this.levelId = levelId;
    }

    public int getSkillId() {
        return skillId;
    }

    public void setSkillId(int skillId) {
        this.skillId = skillId;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "SkillLevel{" +
                "levelId=" + levelId +
                ", skillId=" + skillId +
                ", levelNumber=" + levelNumber +
                ", levelName='" + levelName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

