package utils;

import models.*;
import services.*;
import java.util.*;

public class AdminUtils {
    private SkillService skillService;
    private LearningMaterialService materialService;
    private QuizService quizService;
    private ProgressService progressService;
    private Scanner scanner;

    public AdminUtils() {
        this.skillService = new SkillService();
        this.materialService = new LearningMaterialService();
        this.quizService = new QuizService();
        this.progressService = new ProgressService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Admin menu to manage skills, materials, and quizzes
     */
    public void showAdminMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║            ADMIN MANAGEMENT PANEL               ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");

        while (true) {
            System.out.println("┌─ ADMIN MENU ────────────────────────┐");
            System.out.println("│ 1. Add New Skill                    │");
            System.out.println("│ 2. Add Skill Level                  │");
            System.out.println("│ 3. Add Learning Material            │");
            System.out.println("│ 4. Create Quiz                      │");
            System.out.println("│ 5. Add Quiz Question                │");
            System.out.println("│ 6. View All Skills                  │");
            System.out.println("│ 7. Generate System Report           │");
            System.out.println("│ 8. Exit Admin Panel                 │");
            System.out.println("└─────────────────────────────────────┘");
            System.out.print("→ Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addNewSkill();
                    break;
                case "2":
                    addSkillLevel();
                    break;
                case "3":
                    addLearningMaterial();
                    break;
                case "4":
                    createQuiz();
                    break;
                case "5":
                    addQuizQuestion();
                    break;
                case "6":
                    viewAllSkills();
                    break;
                case "7":
                    generateSystemReport();
                    break;
                case "8":
                    return;
                default:
                    System.out.println("✗ Invalid choice!");
            }
        }
    }

    /**
     * Add new skill to the system
     */
    private void addNewSkill() {
        System.out.println("\n├─ ADD NEW SKILL ────────────────────┐");
        System.out.print("Enter skill name: ");
        String skillName = scanner.nextLine().trim();

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Enter total levels: ");
        try {
            int totalLevels = Integer.parseInt(scanner.nextLine().trim());
            if (skillService.addSkill(skillName, description, category, totalLevels)) {
                System.out.println("✓ Skill added successfully!");
            } else {
                System.out.println("✗ Failed to add skill.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid number!");
        }
    }

    /**
     * Add skill level
     */
    private void addSkillLevel() {
        System.out.println("\n├─ ADD SKILL LEVEL ──────────────────┐");
        List<Skill> skills = skillService.getAllSkills();

        if (skills.isEmpty()) {
            System.out.println("! No skills available. Create a skill first.");
            return;
        }

        System.out.println("Available skills:");
        for (Skill skill : skills) {
            System.out.println("[" + skill.getSkillId() + "] " + skill.getSkillName());
        }

        System.out.print("Enter skill ID: ");
        try {
            int skillId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter level number: ");
            int levelNumber = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter level name: ");
            String levelName = scanner.nextLine().trim();

            System.out.print("Enter level description: ");
            String description = scanner.nextLine().trim();

            if (skillService.addSkillLevel(skillId, levelNumber, levelName, description)) {
                System.out.println("✓ Skill level added successfully!");
            } else {
                System.out.println("✗ Failed to add skill level.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Add learning material
     */
    private void addLearningMaterial() {
        System.out.println("\n├─ ADD LEARNING MATERIAL ────────────┐");

        System.out.print("Enter level ID: ");
        try {
            int levelId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter title: ");
            String title = scanner.nextLine().trim();

            System.out.println("Material type:");
            System.out.println("1. Article");
            System.out.println("2. Video");
            System.out.print("Choose type: ");
            String typeChoice = scanner.nextLine().trim();
            String type = typeChoice.equals("1") ? "article" : typeChoice.equals("2") ? "video" : "";

            if (type.isEmpty()) {
                System.out.println("✗ Invalid type!");
                return;
            }

            System.out.print("Enter content description: ");
            String content = scanner.nextLine().trim();

            System.out.print("Enter URL/resource link: ");
            String url = scanner.nextLine().trim();

            System.out.print("Enter duration (in minutes): ");
            int duration = Integer.parseInt(scanner.nextLine().trim());

            if (materialService.addMaterial(levelId, title, type, content, url, duration)) {
                System.out.println("✓ Material added successfully!");
            } else {
                System.out.println("✗ Failed to add material.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Create quiz for a level
     */
    private void createQuiz() {
        System.out.println("\n├─ CREATE QUIZ ──────────────────────┐");

        System.out.print("Enter level ID: ");
        try {
            int levelId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter quiz title: ");
            String title = scanner.nextLine().trim();

            System.out.print("Enter quiz description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Enter passing score (%): ");
            int passingScore = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter total questions: ");
            int totalQuestions = Integer.parseInt(scanner.nextLine().trim());

            if (quizService.addQuiz(levelId, title, description, passingScore, totalQuestions)) {
                System.out.println("✓ Quiz created successfully!");
            } else {
                System.out.println("✗ Failed to create quiz.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * Add quiz question
     */
    private void addQuizQuestion() {
        System.out.println("\n├─ ADD QUIZ QUESTION ────────────────┐");

        System.out.print("Enter quiz ID: ");
        try {
            int quizId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter question text: ");
            String questionText = scanner.nextLine().trim();

            System.out.print("Enter option A: ");
            String optionA = scanner.nextLine().trim();

            System.out.print("Enter option B: ");
            String optionB = scanner.nextLine().trim();

            System.out.print("Enter option C: ");
            String optionC = scanner.nextLine().trim();

            System.out.print("Enter option D: ");
            String optionD = scanner.nextLine().trim();

            System.out.print("Enter correct answer (A/B/C/D): ");
            String correctAnswer = scanner.nextLine().trim().toUpperCase();

            if (!correctAnswer.matches("[ABCD]")) {
                System.out.println("✗ Invalid correct answer!");
                return;
            }

            if (quizService.addQuizQuestion(quizId, questionText, optionA, optionB, optionC, optionD, correctAnswer)) {
                System.out.println("✓ Question added successfully!");
            } else {
                System.out.println("✗ Failed to add question.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
        }
    }

    /**
     * View all skills and their levels
     */
    private void viewAllSkills() {
        System.out.println("\n├─ ALL SKILLS ───────────────────────┐");
        List<Skill> skills = skillService.getAllSkills();

        if (skills.isEmpty()) {
            System.out.println("! No skills in the system.");
            return;
        }

        for (Skill skill : skills) {
            System.out.println("\n[" + skill.getSkillId() + "] " + skill.getSkillName());
            System.out.println("    Category: " + skill.getCategory());
            System.out.println("    Description: " + skill.getDescription());
            System.out.println("    Total Levels: " + skill.getTotalLevels());

            List<SkillLevel> levels = skillService.getSkillLevels(skill.getSkillId());
            System.out.println("    Levels:");
            for (SkillLevel level : levels) {
                System.out.println("      ├─ Level " + level.getLevelNumber() + ": " + level.getLevelName());
            }
        }
    }

    /**
     * Generate comprehensive system report
     */
    private void generateSystemReport() {
        System.out.println("\n╔════════════════ SYSTEM REPORT ════════════════╗");

        List<Skill> skills = skillService.getAllSkills();
        System.out.println("║ Total Skills: " + skills.size());

        int totalLevels = 0;
        for (Skill skill : skills) {
            totalLevels += skillService.getSkillLevels(skill.getSkillId()).size();
        }
        System.out.println("║ Total Levels: " + totalLevels);

        System.out.println("╚════════════════════════════════════════════════╝");

        System.out.println("\nSkill Distribution:");
        for (Skill skill : skills) {
            List<SkillLevel> levels = skillService.getSkillLevels(skill.getSkillId());
            int materialCount = 0;
            for (SkillLevel level : levels) {
                materialCount += materialService.getMaterialsForLevel(level.getLevelId()).size();
            }
            System.out.println("  • " + skill.getSkillName() + ": " + levels.size() + " levels, " + materialCount + " materials");
        }
    }
}

