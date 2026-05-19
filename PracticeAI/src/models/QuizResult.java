package models;

import java.util.*;

public class QuizResult {
    private int resultId;
    private int userId;
    private int quizId;
    private Date completionDate;
    private int correctAnswers;
    private int totalQuestions;
    private double scorePercentage;
    private boolean passed;

    public QuizResult() {}

    public QuizResult(int userId, int quizId, int correctAnswers, int totalQuestions) {
        this.userId = userId;
        this.quizId = quizId;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.completionDate = new Date();
        calculateScore();
    }

    private void calculateScore() {
        this.scorePercentage = (double) correctAnswers / totalQuestions * 100;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }

    public boolean isPassed() {
        return passed;
    }

    // Getters and Setters
    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getQuizId() {
        return quizId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public Date getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(Date completionDate) {
        this.completionDate = completionDate;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
        calculateScore();
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
        calculateScore();
    }

    public double getScorePercentage() {
        return scorePercentage;
    }

    @Override
    public String toString() {
        return "QuizResult{" +
                "resultId=" + resultId +
                ", userId=" + userId +
                ", quizId=" + quizId +
                ", correctAnswers=" + correctAnswers +
                ", totalQuestions=" + totalQuestions +
                ", scorePercentage=" + String.format("%.2f", scorePercentage) + "%" +
                ", passed=" + passed +
                '}';
    }
}

