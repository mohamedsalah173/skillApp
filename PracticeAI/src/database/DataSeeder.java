package database;

import services.*;

public class DataSeeder {
    private SkillService skillService;
    private LearningMaterialService materialService;
    private QuizService quizService;

    public DataSeeder() {
        this.skillService = new SkillService();
        this.materialService = new LearningMaterialService();
        this.quizService = new QuizService();
    }

    /**
     * Seed initial data into database
     */
    public void seedData() {
        System.out.println("\n📥 Seeding database with sample data...\n");

        // Create Java Skill with 4 levels
        skillService.addSkill("Java Programming", 
            "Learn core Java concepts from basics to advanced OOP principles", 
            "Programming", 4);
        addJavaSkillData();

        // Create Python Skill with 4 levels
        skillService.addSkill("Python Development", 
            "Master Python programming language and frameworks", 
            "Programming", 4);
        addPythonSkillData();

        // Create Web Development Skill with 5 levels
        skillService.addSkill("Web Development", 
            "Build modern responsive web applications with HTML, CSS, and JavaScript", 
            "Web", 5);
        addWebDevSkillData();

        // Create Machine Learning Skill with 3 levels
        skillService.addSkill("Machine Learning", 
            "Understand ML algorithms, data preprocessing, and model deployment", 
            "AI/ML", 3);
        addMLSkillData();

        System.out.println("✓ Data seeding completed successfully!\n");
    }

    private void addJavaSkillData() {
        // Level 1: Basics
        skillService.addSkillLevel(1, 1, "Java Basics", "Learn Java fundamentals and syntax");
        materialService.addMaterial(1, "Java Installation & Setup", "article", 
            "Step-by-step guide to install JDK and configure environment", 
            "https://example.com/java-setup", 15);
        materialService.addMaterial(1, "Variables and Data Types", "article",
            "Understanding primitives and reference types in Java",
            "https://example.com/data-types", 20);
        materialService.addMaterial(1, "Introduction to Java", "video",
            "Beginner-friendly Java tutorial",
            "https://youtube.com/java-intro", 45);
        quizService.addQuiz(1, "Java Basics Quiz", "Test your knowledge on Java fundamentals", 70, 5);
        addJavaBasicsQuestions(1);

        // Level 2: OOP Concepts
        skillService.addSkillLevel(1, 2, "Object-Oriented Programming", "Master OOP principles");
        materialService.addMaterial(2, "Classes and Objects", "article",
            "Understanding classes, objects, and encapsulation",
            "https://example.com/classes", 25);
        materialService.addMaterial(2, "Inheritance and Polymorphism", "article",
            "Learn about inheritance, method overriding, and polymorphism",
            "https://example.com/inheritance", 30);
        materialService.addMaterial(2, "OOP Deep Dive", "video",
            "Comprehensive video on OOP concepts",
            "https://youtube.com/oop-concepts", 60);
        quizService.addQuiz(2, "OOP Quiz", "Test your understanding of OOP", 75, 6);
        addOOPQuestions(2);

        // Level 3: Advanced Features
        skillService.addSkillLevel(1, 3, "Advanced Java", "Explore exception handling and collections");
        materialService.addMaterial(3, "Exception Handling", "article",
            "Try-catch blocks and custom exceptions",
            "https://example.com/exceptions", 20);
        materialService.addMaterial(3, "Collections Framework", "article",
            "Lists, Sets, Maps, and iterators",
            "https://example.com/collections", 35);
        quizService.addQuiz(3, "Advanced Java Quiz", "Test advanced Java knowledge", 75, 7);

        // Level 4: Mastery
        skillService.addSkillLevel(1, 4, "Java Mastery", "Professional Java development");
        materialService.addMaterial(4, "Design Patterns", "article",
            "Singleton, Factory, Observer, and more patterns",
            "https://example.com/patterns", 40);
        materialService.addMaterial(4, "Java Best Practices", "video",
            "Professional-level coding practices",
            "https://youtube.com/best-practices", 50);
        quizService.addQuiz(4, "Java Mastery Quiz", "Final certification quiz", 80, 10);
    }

    private void addJavaBasicsQuestions(int quizId) {
        quizService.addQuizQuestion(quizId, "Which keyword is used to create a class in Java?",
            "function", "class", "object", "interface", "B");
        quizService.addQuizQuestion(quizId, "What is the main method signature in Java?",
            "public static void main(String[] args)", "public void main(String args)", 
            "static void main()", "void main(String[] args)", "A");
        quizService.addQuizQuestion(quizId, "Which is a primitive data type?",
            "String", "Array", "int", "Class", "C");
        quizService.addQuizQuestion(quizId, "What is the default value of an int variable?",
            "null", "0", "undefined", "1", "B");
        quizService.addQuizQuestion(quizId, "Which operator is used for string concatenation?",
            "-", "/", "+", "*", "C");
    }

    private void addOOPQuestions(int quizId) {
        quizService.addQuizQuestion(quizId, "What is encapsulation?",
            "Wrapping data and methods in a class", "Creating new objects", "Inheriting from parent class", "Using interfaces", "A");
        quizService.addQuizQuestion(quizId, "Which keyword is used for inheritance?",
            "implements", "extends", "inherits", "import", "B");
        quizService.addQuizQuestion(quizId, "What is polymorphism?",
            "Many forms of the same method", "Creating multiple classes", "Using multiple constructors", "Importing packages", "A");
    }

    private void addPythonSkillData() {
        skillService.addSkillLevel(2, 1, "Python Basics", "Learn Python syntax and fundamentals");
        materialService.addMaterial(5, "Python Installation", "article",
            "Install Python and configure IDE",
            "https://example.com/python-setup", 15);
        materialService.addMaterial(5, "Python Syntax", "article",
            "Variables, operators, and control flow",
            "https://example.com/python-syntax", 25);
        materialService.addMaterial(5, "Python Tutorial", "video",
            "Complete Python basics tutorial",
            "https://youtube.com/python-basics", 50);
        quizService.addQuiz(5, "Python Basics Quiz", "Test Python fundamentals", 70, 5);

        skillService.addSkillLevel(2, 2, "Object-Oriented Python", "OOP in Python");
        materialService.addMaterial(6, "Classes and Inheritance", "article",
            "Creating classes and using inheritance in Python",
            "https://example.com/python-oop", 30);
        materialService.addMaterial(6, "Python OOP Video", "video",
            "Object-oriented programming in Python",
            "https://youtube.com/python-oop", 60);
        quizService.addQuiz(6, "Python OOP Quiz", "Test OOP knowledge", 72, 6);

        skillService.addSkillLevel(2, 3, "Libraries and Frameworks", "NumPy, Pandas, Django");
        skillService.addSkillLevel(2, 4, "Advanced Python", "Decorators, generators, async");
    }

    private void addWebDevSkillData() {
        // Level 1: HTML/CSS Basics
        skillService.addSkillLevel(3, 1, "HTML & CSS Fundamentals", "Structure and styling web pages");
        materialService.addMaterial(7, "HTML Basics", "article",
            "HTML tags, elements, and document structure",
            "https://example.com/html-basics", 25);
        materialService.addMaterial(7, "CSS Styling", "article",
            "Selectors, properties, and layout techniques",
            "https://example.com/css-styling", 30);
        quizService.addQuiz(7, "HTML/CSS Quiz", "Test HTML and CSS knowledge", 70, 5);

        // Level 2: JavaScript
        skillService.addSkillLevel(3, 2, "JavaScript Fundamentals", "Client-side scripting");
        materialService.addMaterial(8, "JavaScript Basics", "article",
            "Variables, functions, and DOM manipulation",
            "https://example.com/js-basics", 35);
        quizService.addQuiz(8, "JavaScript Quiz", "Fundamentals of JavaScript", 70, 6);

        // Level 3: Responsive Design
        skillService.addSkillLevel(3, 3, "Responsive Web Design", "Mobile-friendly websites");
        
        // Level 4: Frameworks
        skillService.addSkillLevel(3, 4, "Frontend Frameworks", "React, Vue, Angular");
        
        // Level 5: Full Stack
        skillService.addSkillLevel(3, 5, "Full Stack Development", "Frontend and Backend");
    }

    private void addMLSkillData() {
        skillService.addSkillLevel(4, 1, "ML Fundamentals", "Introduction to machine learning");
        materialService.addMaterial(16, "ML Concepts", "article",
            "Supervised and unsupervised learning",
            "https://example.com/ml-intro", 30);
        quizService.addQuiz(16, "ML Basics Quiz", "Test ML knowledge", 70, 5);

        skillService.addSkillLevel(4, 2, "Algorithms", "Decision trees, regression, clustering");
        skillService.addSkillLevel(4, 3, "Deep Learning", "Neural networks and TensorFlow");
    }
}

