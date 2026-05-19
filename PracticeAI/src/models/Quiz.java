package models;

public class Quiz {
    private int quizId;
    private int levelId;
    private String title;
    private String description;
    private int passingScore; // percentage required to pass (e.g., 70)
    private int totalQuestions;

    public Quiz() {}

    public Quiz(int levelId, String title, String description, int passingScore, int totalQuestions) {
        this.levelId = levelId;
        this.title = title;
        this.description = description;
        this.passingScore = passingScore;
        this.totalQuestions = totalQuestions;
    }

    // Getters and Setters
    public int getQuizId() {
        return quizId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPassingScore() {
        return passingScore;
    }

    public void setPassingScore(int passingScore) {
        this.passingScore = passingScore;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    @Override
    public String toString() {
        return "Quiz{" +
                "quizId=" + quizId +
                ", levelId=" + levelId +
                ", title='" + title + '\'' +
                ", passingScore=" + passingScore +
                ", totalQuestions=" + totalQuestions +
                '}';
    }
}

