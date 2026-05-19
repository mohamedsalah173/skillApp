package services;

import models.*;
import database.DatabaseManager;
import java.sql.*;
import java.util.*;

public class QuizService {
    private DatabaseManager dbManager;

    public QuizService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Get quiz for a skill level
     */
    public Quiz getQuizForLevel(int levelId) {
        try {
            String query = "SELECT * FROM quizzes WHERE levelId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    Quiz quiz = new Quiz();
                    quiz.setQuizId(rs.getInt("quizId"));
                    quiz.setLevelId(rs.getInt("levelId"));
                    quiz.setTitle(rs.getString("title"));
                    quiz.setDescription(rs.getString("description"));
                    quiz.setPassingScore(rs.getInt("passingScore"));
                    quiz.setTotalQuestions(rs.getInt("totalQuestions"));
                    return quiz;
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving quiz: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all questions for a quiz
     */
    public List<QuizQuestion> getQuizQuestions(int quizId) {
        List<QuizQuestion> questions = new ArrayList<>();
        try {
            String query = "SELECT * FROM quizQuestions WHERE quizId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, quizId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    QuizQuestion question = new QuizQuestion();
                    question.setQuestionId(rs.getInt("questionId"));
                    question.setQuizId(rs.getInt("quizId"));
                    question.setQuestionText(rs.getString("questionText"));
                    question.setOptionA(rs.getString("optionA"));
                    question.setOptionB(rs.getString("optionB"));
                    question.setOptionC(rs.getString("optionC"));
                    question.setOptionD(rs.getString("optionD"));
                    question.setCorrectAnswer(rs.getString("correctAnswer"));
                    questions.add(question);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving quiz questions: " + e.getMessage());
        }
        return questions;
    }

    /**
     * Add a quiz
     */
    public boolean addQuiz(int levelId, String title, String description, int passingScore, int totalQuestions) {
        try {
            String query = "INSERT INTO quizzes (levelId, title, description, passingScore, totalQuestions) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, levelId);
                ps.setString(2, title);
                ps.setString(3, description);
                ps.setInt(4, passingScore);
                ps.setInt(5, totalQuestions);
                ps.executeUpdate();
                System.out.println("✓ Quiz added successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error adding quiz: " + e.getMessage());
            return false;
        }
    }

    /**
     * Add quiz question
     */
    public boolean addQuizQuestion(int quizId, String questionText, String optionA, String optionB, 
                                   String optionC, String optionD, String correctAnswer) {
        try {
            String query = "INSERT INTO quizQuestions (quizId, questionText, optionA, optionB, optionC, optionD, correctAnswer) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, quizId);
                ps.setString(2, questionText);
                ps.setString(3, optionA);
                ps.setString(4, optionB);
                ps.setString(5, optionC);
                ps.setString(6, optionD);
                ps.setString(7, correctAnswer);
                ps.executeUpdate();
                System.out.println("✓ Quiz question added successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error adding quiz question: " + e.getMessage());
            return false;
        }
    }

    /**
     * Submit quiz answers and get result
     */
    public QuizResult submitQuizAnswers(int userId, int quizId, Map<Integer, String> answers) {
        try {
            List<QuizQuestion> questions = getQuizQuestions(quizId);
            int correctCount = 0;

            // Check answers
            for (QuizQuestion question : questions) {
                String userAnswer = answers.getOrDefault(question.getQuestionId(), "");
                if (userAnswer.equalsIgnoreCase(question.getCorrectAnswer())) {
                    correctCount++;
                }
            }

            // Create quiz result
            QuizResult result = new QuizResult(userId, quizId, correctCount, questions.size());
            
            // Get passing score from quiz
            Quiz quiz = getQuizForLevel(getQuizLevelId(quizId));
            if (quiz != null) {
                result.setPassed(result.getScorePercentage() >= quiz.getPassingScore());
            }

            // Save to database
            String query = "INSERT INTO quizResults (userId, quizId, correctAnswers, totalQuestions, scorePercentage, passed) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ps.setInt(2, quizId);
                ps.setInt(3, correctCount);
                ps.setInt(4, questions.size());
                ps.setDouble(5, result.getScorePercentage());
                ps.setBoolean(6, result.isPassed());
                ps.executeUpdate();
                System.out.println("✓ Quiz result saved!");
            }

            return result;
        } catch (SQLException e) {
            System.out.println("✗ Error submitting quiz: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get quiz level ID
     */
    private int getQuizLevelId(int quizId) {
        try {
            String query = "SELECT levelId FROM quizzes WHERE quizId = ?";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, quizId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return rs.getInt("levelId");
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving quiz level: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Get quiz results for user
     */
    public List<QuizResult> getUserQuizResults(int userId) {
        List<QuizResult> results = new ArrayList<>();
        try {
            String query = "SELECT * FROM quizResults WHERE userId = ? ORDER BY completionDate DESC";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    QuizResult result = new QuizResult();
                    result.setResultId(rs.getInt("resultId"));
                    result.setUserId(rs.getInt("userId"));
                    result.setQuizId(rs.getInt("quizId"));
                    result.setCorrectAnswers(rs.getInt("correctAnswers"));
                    result.setTotalQuestions(rs.getInt("totalQuestions"));
                    result.setCompletionDate(rs.getTimestamp("completionDate"));
                    result.setPassed(rs.getBoolean("passed"));
                    results.add(result);
                }
            }
        } catch (SQLException e) {
            System.out.println("✗ Error retrieving quiz results: " + e.getMessage());
        }
        return results;
    }

    /**
     * Check if user passed quiz
     */
    public boolean hasUserPassedQuiz(int userId, int quizId) {
        try {
            String query = "SELECT COUNT(*) FROM quizResults WHERE userId = ? AND quizId = ? AND passed = 1";
            try (PreparedStatement ps = dbManager.getConnection().prepareStatement(query)) {
                ps.setInt(1, userId);
                ps.setInt(2, quizId);
                ResultSet rs = ps.executeQuery();
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("✗ Error checking quiz status: " + e.getMessage());
            return false;
        }
    }
}

