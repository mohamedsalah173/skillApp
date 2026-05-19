package database;

import java.sql.*;
import java.util.*;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private static final String DB_FILE = "skillapp.db";

    private DatabaseManager() {}

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public void initialize() {
        try {
            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:" + DB_FILE;
            connection = DriverManager.getConnection(url);
            System.out.println("✓ Database connected successfully!");
            createTables();
        } catch (Exception e) {
            System.out.println("✗ Database connection failed: " + e.getMessage());
        }
    }

    private void createTables() {
        try (Statement statement = connection.createStatement()) {
            // Users table
            statement.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "userId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "email TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "fullName TEXT," +
                    "registrationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")");

            // Skills table
            statement.execute("CREATE TABLE IF NOT EXISTS skills (" +
                    "skillId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "skillName TEXT UNIQUE NOT NULL," +
                    "description TEXT," +
                    "category TEXT," +
                    "totalLevels INTEGER DEFAULT 5" +
                    ")");

            // Skill levels table
            statement.execute("CREATE TABLE IF NOT EXISTS skillLevels (" +
                    "levelId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "skillId INTEGER NOT NULL," +
                    "levelNumber INTEGER NOT NULL," +
                    "levelName TEXT NOT NULL," +
                    "description TEXT," +
                    "FOREIGN KEY(skillId) REFERENCES skills(skillId)" +
                    ")");

            // Learning materials table
            statement.execute("CREATE TABLE IF NOT EXISTS learningMaterials (" +
                    "materialId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "levelId INTEGER NOT NULL," +
                    "title TEXT NOT NULL," +
                    "type TEXT NOT NULL," +
                    "content TEXT," +
                    "url TEXT," +
                    "duration INTEGER," +
                    "FOREIGN KEY(levelId) REFERENCES skillLevels(levelId)" +
                    ")");

            // Learning plans table
            statement.execute("CREATE TABLE IF NOT EXISTS learningPlans (" +
                    "planId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "userId INTEGER NOT NULL," +
                    "skillId INTEGER NOT NULL," +
                    "levelId INTEGER NOT NULL," +
                    "durationWeeks INTEGER," +
                    "startDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "endDate TIMESTAMP," +
                    "completed BOOLEAN DEFAULT 0," +
                    "FOREIGN KEY(userId) REFERENCES users(userId)," +
                    "FOREIGN KEY(skillId) REFERENCES skills(skillId)," +
                    "FOREIGN KEY(levelId) REFERENCES skillLevels(levelId)" +
                    ")");

            // Quizzes table
            statement.execute("CREATE TABLE IF NOT EXISTS quizzes (" +
                    "quizId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "levelId INTEGER NOT NULL," +
                    "title TEXT NOT NULL," +
                    "description TEXT," +
                    "passingScore INTEGER DEFAULT 70," +
                    "totalQuestions INTEGER," +
                    "FOREIGN KEY(levelId) REFERENCES skillLevels(levelId)" +
                    ")");

            // Quiz questions table
            statement.execute("CREATE TABLE IF NOT EXISTS quizQuestions (" +
                    "questionId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "quizId INTEGER NOT NULL," +
                    "questionText TEXT NOT NULL," +
                    "optionA TEXT NOT NULL," +
                    "optionB TEXT NOT NULL," +
                    "optionC TEXT NOT NULL," +
                    "optionD TEXT NOT NULL," +
                    "correctAnswer TEXT NOT NULL," +
                    "FOREIGN KEY(quizId) REFERENCES quizzes(quizId)" +
                    ")");

            // Quiz results table
            statement.execute("CREATE TABLE IF NOT EXISTS quizResults (" +
                    "resultId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "userId INTEGER NOT NULL," +
                    "quizId INTEGER NOT NULL," +
                    "completionDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "correctAnswers INTEGER," +
                    "totalQuestions INTEGER," +
                    "scorePercentage REAL," +
                    "passed BOOLEAN," +
                    "FOREIGN KEY(userId) REFERENCES users(userId)," +
                    "FOREIGN KEY(quizId) REFERENCES quizzes(quizId)" +
                    ")");

            // User progress table
            statement.execute("CREATE TABLE IF NOT EXISTS userProgress (" +
                    "progressId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "userId INTEGER NOT NULL," +
                    "skillId INTEGER NOT NULL," +
                    "currentLevel INTEGER DEFAULT 1," +
                    "completedMaterials INTEGER DEFAULT 0," +
                    "enrollmentDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "lastActivityDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "overallProgress REAL DEFAULT 0," +
                    "UNIQUE(userId, skillId)," +
                    "FOREIGN KEY(userId) REFERENCES users(userId)," +
                    "FOREIGN KEY(skillId) REFERENCES skills(skillId)" +
                    ")");

            System.out.println("✓ All tables created/verified successfully!");
        } catch (SQLException e) {
            System.out.println("✗ Error creating tables: " + e.getMessage());
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("✗ Error closing connection: " + e.getMessage());
        }
    }
}

