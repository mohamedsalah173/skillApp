package models;

public class LearningMaterial {
    private int materialId;
    private int levelId;
    private String title;
    private String type; // "article" or "video"
    private String content;
    private String url;
    private int duration; // in minutes

    public LearningMaterial() {}

    public LearningMaterial(int levelId, String title, String type, String content, String url, int duration) {
        this.levelId = levelId;
        this.title = title;
        this.type = type;
        this.content = content;
        this.url = url;
        this.duration = duration;
    }

    // Getters and Setters
    public int getMaterialId() {
        return materialId;
    }

    public void setMaterialId(int materialId) {
        this.materialId = materialId;
    }

    public int getLevelId() {
        return levelId;
    }

    public void setLevelId(int levelId) {
        this.levelId = levelId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "LearningMaterial{" +
                "materialId=" + materialId +
                ", levelId=" + levelId +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", url='" + url + '\'' +
                ", duration=" + duration +
                '}';
    }
}

