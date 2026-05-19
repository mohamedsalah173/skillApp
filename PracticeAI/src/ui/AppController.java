package ui;

import models.*;
import services.*;
import database.DatabaseManager;
import java.util.*;

public class AppController {
    private AuthenticationService authService;
    private SkillService skillService;
    private LearningPlanService planService;
    private LearningMaterialService materialService;
    private QuizService quizService;
    private ProgressService progressService;
    private User currentUser;
    private Scanner scanner;

    public AppController() {
        this.authService = new AuthenticationService();
        this.skillService = new SkillService();
        this.planService = new LearningPlanService();
        this.materialService = new LearningMaterialService();
        this.quizService = new QuizService();
        this.progressService = new ProgressService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Start the application
     */
    public void start() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║     SKILL DEVELOPMENT LEARNING PLATFORM          ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");

        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }

    /**
     * Main menu before login
     */
    private void showMainMenu() {
        System.out.println("\n┌─ MAIN MENU ─────────────────────────┐");
        System.out.println("│ 1. Register                         │");
        System.out.println("│ 2. Login                            │");
        System.out.println("│ 3. Exit                             │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("→ Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                registerUser();
                break;
            case "2":
                loginUser();
                break;
            case "3":
                ExitApp();
                break;
            default:
                System.out.println("✗ Invalid choice. Please try again.");
        }
    }

    /**
     * User menu after login
     */
    private void showUserMenu() {
        System.out.println("\n┌─ USER MENU ─────────────────────────┐");
        System.out.println("│ 1. Browse Skills                    │");
        System.out.println("│ 2. My Learning Progress             │");
        System.out.println("│ 3. Start Learning Plan              │");
        System.out.println("│ 4. Take Quiz                        │");
        System.out.println("│ 5. View Materials                   │");
        System.out.println("│ 6. Logout                           │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("→ Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                browseSkills();
                break;
            case "2":
                viewProgress();
                break;
            case "3":
                startLearningPlan();
                break;
            case "4":
                takeQuiz();
                break;
            case "5":
                viewMaterials();
                break;
            case "6":
                logout();
                break;
            default:
                System.out.println("✗ Invalid choice. Please try again.");
        }
    }

    /**
     * Register a new user
     */
    private void registerUser() {
        System.out.println("\n├─ REGISTRATION ─────────────────────┐");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine().trim();

        if (authService.registerUser(username, email, password, fullName)) {
            System.out.println("✓ Registration successful! Please login.");
        } else {
            System.out.println("✗ Registration failed!");
        }
    }

    /**
     * Login user
     */
    private void loginUser() {
        System.out.println("\n├─ LOGIN ────────────────────────────┐");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        currentUser = authService.loginUser(username, password);
    }

    /**
     * Browse and enroll in skills
     */
    private void browseSkills() {
        System.out.println("\n├─ AVAILABLE SKILLS ─────────────────┐");
        List<Skill> skills = skillService.getAllSkills();

        if (skills.isEmpty()) {
            System.out.println("! No skills available in system.");
            return;
        }

        for (Skill skill : skills) {
            System.out.println("\n[" + skill.getSkillId() + "] " + skill.getSkillName());
            System.out.println("    Category: " + skill.getCategory());
            System.out.println("    Description: " + skill.getDescription());
            System.out.println("    Levels: " + skill.getTotalLevels());
        }

        System.out.print("\nEnter skill ID to enroll (or 0 to skip): ");
        try {
            int skillId = Integer.parseInt(scanner.nextLine().trim());
            if (skillId > 0) {
                if (skillService.enrollUserInSkill(currentUser.getUserId(), skillId)) {
                    System.out.println("✓ Successfully enrolled in skill!");
                } else {
                    System.out.println("✗ Could not enroll in skill.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * View user progress
     */
    private void viewProgress() {
        System.out.println("\n├─ MY PROGRESS ──────────────────────┐");
        List<UserProgress> progressList = progressService.getAllUserProgress(currentUser.getUserId());

        if (progressList.isEmpty()) {
            System.out.println("! You haven't enrolled in any skills yet.");
            return;
        }

        for (UserProgress progress : progressList) {
            Skill skill = skillService.getSkillById(progress.getSkillId());
            System.out.println("\nSkill: " + skill.getSkillName());
            System.out.println("  Level: " + progress.getCurrentLevel() + "/" + skill.getTotalLevels());
            System.out.println("  Progress: " + String.format("%.2f", progress.getOverallProgress()) + "%");
            System.out.println("  Materials Completed: " + progress.getCompletedMaterials());
        }
    }

    /**
     * Start a learning plan
     */
    private void startLearningPlan() {
        System.out.println("\n├─ START LEARNING PLAN ──────────────┐");
        List<Skill> enrolledSkills = skillService.getUserEnrolledSkills(currentUser.getUserId());

        if (enrolledSkills.isEmpty()) {
            System.out.println("! You must enroll in a skill first.");
            return;
        }

        System.out.println("Your enrolled skills:");
        for (Skill skill : enrolledSkills) {
            System.out.println("[" + skill.getSkillId() + "] " + skill.getSkillName());
        }

        System.out.print("Enter skill ID: ");
        try {
            int skillId = Integer.parseInt(scanner.nextLine().trim());
            Skill skill = skillService.getSkillById(skillId);
            if (skill == null) {
                System.out.println("✗ Skill not found!");
                return;
            }

            UserProgress progress = progressService.getUserProgress(currentUser.getUserId(), skillId);
            List<SkillLevel> levels = skillService.getSkillLevels(skillId);

            if (progress == null || levels.isEmpty()) {
                System.out.println("✗ Cannot start learning plan.");
                return;
            }

            SkillLevel currentLevel = skillService.getSkillLevel(findLevelId(skillId, progress.getCurrentLevel()));
            System.out.println("\nStarting Level " + progress.getCurrentLevel() + ": " + currentLevel.getLevelName());

            System.out.println("\nChoose learning duration:");
            System.out.println("1. 1 Week");
            System.out.println("2. 2 Weeks");
            System.out.print("→ Choice: ");
            String durationChoice = scanner.nextLine().trim();

            int durationWeeks = durationChoice.equals("1") ? 1 : durationChoice.equals("2") ? 2 : 0;
            if (durationWeeks == 0) {
                System.out.println("✗ Invalid duration!");
                return;
            }

            // Get materials for current level
            List<LearningMaterial> materials = materialService.getMaterialsForLevel(currentLevel.getLevelId());
            List<Integer> materialIds = new ArrayList<>();
            for (LearningMaterial m : materials) {
                materialIds.add(m.getMaterialId());
            }

            // Create learning plan
            int planId = planService.createLearningPlan(currentUser.getUserId(), skillId, 
                                                        currentLevel.getLevelId(), durationWeeks, materialIds);
            if (planId > 0) {
                System.out.println("\n✓ Learning plan created with plan ID: " + planId);
                System.out.println("\nYour personalized learning schedule:");
                List<String> schedule = planService.generateLearningSchedule(durationWeeks, materials.size());
                for (String week : schedule) {
                    System.out.println("  • " + week);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Take quiz for current level
     */
    private void takeQuiz() {
        System.out.println("\n├─ TAKE QUIZ ────────────────────────┐");
        List<Skill> enrolledSkills = skillService.getUserEnrolledSkills(currentUser.getUserId());

        if (enrolledSkills.isEmpty()) {
            System.out.println("! You must enroll in a skill first.");
            return;
        }

        System.out.println("Available skills:");
        for (Skill skill : enrolledSkills) {
            System.out.println("[" + skill.getSkillId() + "] " + skill.getSkillName());
        }

        System.out.print("Enter skill ID: ");
        try {
            int skillId = Integer.parseInt(scanner.nextLine().trim());
            UserProgress progress = progressService.getUserProgress(currentUser.getUserId(), skillId);
            int levelId = findLevelId(skillId, progress.getCurrentLevel());

            Quiz quiz = quizService.getQuizForLevel(levelId);
            if (quiz == null) {
                System.out.println("! No quiz available for this level.");
                return;
            }

            System.out.println("\n═══ QUIZ: " + quiz.getTitle() + " ═══");
            System.out.println("Description: " + quiz.getDescription());
            System.out.println("Passing Score: " + quiz.getPassingScore() + "%\n");

            List<QuizQuestion> questions = quizService.getQuizQuestions(quiz.getQuizId());
            Map<Integer, String> answers = new HashMap<>();

            // Present quiz questions
            for (int i = 0; i < questions.size(); i++) {
                QuizQuestion q = questions.get(i);
                System.out.println("Question " + (i + 1) + "/" + questions.size());
                System.out.println(q.getQuestionText());
                System.out.println("  A) " + q.getOptionA());
                System.out.println("  B) " + q.getOptionB());
                System.out.println("  C) " + q.getOptionC());
                System.out.println("  D) " + q.getOptionD());
                System.out.print("Your answer (A/B/C/D): ");
                String answer = scanner.nextLine().trim().toUpperCase();
                if (answer.matches("[ABCD]")) {
                    answers.put(q.getQuestionId(), answer);
                } else {
                    System.out.println("✗ Invalid answer. Skipping...");
                }
                System.out.println();
            }

            // Grade quiz
            QuizResult result = quizService.submitQuizAnswers(currentUser.getUserId(), quiz.getQuizId(), answers);
            if (result != null) {
                displayQuizResult(result, quiz, skillId);
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Display quiz result
     */
    private void displayQuizResult(QuizResult result, Quiz quiz, int skillId) {
        System.out.println("\n╔════════════════ QUIZ RESULT ════════════════╗");
        System.out.println("║ Correct Answers: " + result.getCorrectAnswers() + "/" + result.getTotalQuestions());
        System.out.println("║ Score: " + String.format("%.2f", result.getScorePercentage()) + "%");
        System.out.println("║ Status: " + (result.isPassed() ? "✓ PASSED" : "✗ FAILED"));
        System.out.println("╚═════════════════════════════════════════════╝");

        if (result.isPassed()) {
            System.out.println("\n🎉 Congratulations! You passed the quiz!");
            Skill skill = skillService.getSkillById(skillId);
            System.out.print("Promote to next level? (yes/no): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("yes")) {
                if (progressService.promoteToNextLevel(currentUser.getUserId(), skillId, skill.getTotalLevels())) {
                    System.out.println("✓ You have been promoted to the next level!");
                }
            }
        } else {
            System.out.println("\n! You need to score at least " + quiz.getPassingScore() + "% to pass.");
            System.out.println("Try again to improve your score!");
        }
    }

    /**
     * View learning materials
     */
    private void viewMaterials() {
        System.out.println("\n├─ VIEW MATERIALS ───────────────────┐");
        List<Skill> enrolledSkills = skillService.getUserEnrolledSkills(currentUser.getUserId());

        if (enrolledSkills.isEmpty()) {
            System.out.println("! You must enroll in a skill first.");
            return;
        }

        System.out.println("Your enrolled skills:");
        for (Skill skill : enrolledSkills) {
            System.out.println("[" + skill.getSkillId() + "] " + skill.getSkillName());
        }

        System.out.print("Enter skill ID: ");
        try {
            int skillId = Integer.parseInt(scanner.nextLine().trim());
            UserProgress progress = progressService.getUserProgress(currentUser.getUserId(), skillId);

            // Get current level for user
            int levelId = findLevelId(skillId, progress.getCurrentLevel());
            List<LearningMaterial> materials = materialService.getMaterialsForLevel(levelId);

            if (materials.isEmpty()) {
                System.out.println("! No materials available for this level.");
                return;
            }

            System.out.println("\n📚 Materials for Level " + progress.getCurrentLevel() + ":");
            
            // Display articles and videos separately
            List<LearningMaterial> articles = materialService.getMaterialsByType(levelId, "article");
            List<LearningMaterial> videos = materialService.getMaterialsByType(levelId, "video");

            if (!articles.isEmpty()) {
                System.out.println("\n📄 Articles:");
                for (LearningMaterial article : articles) {
                    System.out.println("  [" + article.getMaterialId() + "] " + article.getTitle());
                    System.out.println("       URL: " + article.getUrl() + " | Duration: " + article.getDuration() + " min");
                }
            }

            if (!videos.isEmpty()) {
                System.out.println("\n📹 Videos:");
                for (LearningMaterial video : videos) {
                    System.out.println("  [" + video.getMaterialId() + "] " + video.getTitle());
                    System.out.println("       URL: " + video.getUrl() + " | Duration: " + video.getDuration() + " min");
                }
            }

            // Mark material as completed
            System.out.print("\nMark material as completed? Enter material ID (or 0 to skip): ");
            try {
                int materialId = Integer.parseInt(scanner.nextLine().trim());
                if (materialId > 0) {
                    double progressIncrement = 100.0 / materials.size();
                    if (progressService.updateProgressAfterMaterial(currentUser.getUserId(), skillId, progressIncrement)) {
                        System.out.println("✓ Material marked as completed!");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("! Skipped.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Helper method to find level ID by skill ID and level number
     */
    private int findLevelId(int skillId, int levelNumber) {
        List<SkillLevel> levels = skillService.getSkillLevels(skillId);
        for (SkillLevel level : levels) {
            if (level.getLevelNumber() == levelNumber) {
                return level.getLevelId();
            }
        }
        return -1;
    }

    /**
     * Logout user
     */
    private void logout() {
        System.out.println("\n✓ Logged out successfully. Goodbye " + currentUser.getFullName() + "!");
        currentUser = null;
    }

    /**
     * Exit application
     */
    private void ExitApp() {
        System.out.println("\n👋 Thank you for using Skill Development Learning Platform!");
        DatabaseManager.getInstance().closeConnection();
        System.exit(0);
    }
}

