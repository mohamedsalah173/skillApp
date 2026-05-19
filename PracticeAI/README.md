# Skill Development Learning Platform

A comprehensive Java-based application that helps users learn and master new skills through structured learning paths, personalized content delivery, and progress tracking with quiz-based progression.

## 🎯 Features

### User Management
- **Registration & Authentication** - Create new user accounts with email verification
- **Profile Management** - View user profile and learning history
- **Security** - Secure login system (can be enhanced with password hashing in production)

### Skill Selection & Enrollment
- **Multiple Skills Available**
  - Java Programming (4 levels)
  - Python Development (4 levels)
  - Web Development (5 levels)
  - Machine Learning (3 levels)
  - And more can be added

- **Flexible Enrollment** - Users can enroll in multiple skills simultaneously

### Learning Materials
- **Diverse Content Types**
  - Articles with detailed explanations
  - Video tutorials with timestamps
  - Structured learning paths
  
- **Content Organization** - Materials organized by skill level
- **Duration Tracking** - Track time spent on each material

### Adaptive Learning Plans
- **Customizable Duration** - Choose between 1-week or 2-week learning schedules
- **Auto-Generated Schedules** - System automatically distributes materials across weeks
- **Progress Tracking** - Monitor materials completed and overall progress

### Quiz & Assessment System
- **Level-Based Quizzes** - Each skill level has a comprehensive quiz
- **Multiple Choice Questions** - 5-10 questions per quiz to test knowledge
- **Passing Criteria** - Minimum 70-80% score required to advance
- **Gated Progression** - Can't advance to next level without passing quiz
- **Result Tracking** - All quiz attempts and scores are saved

### Progress Monitoring
- **Real-Time Metrics**
  - Current level in each skill
  - Overall progress percentage (0-100%)
  - Materials completed count
  - Last activity timestamp

- **Progress Reports** - Detailed reports showing learning statistics
- **Level Advancement** - Automatic promotion after passing quiz

## 📁 Project Structure

```
PracticeAI/
├── src/
│   ├── Main.java                          # Application entry point
│   ├── models/
│   │   ├── User.java                      # User entity
│   │   ├── Skill.java                     # Skill entity
│   │   ├── SkillLevel.java               # Skill level entity
│   │   ├── LearningMaterial.java         # Learning material entity
│   │   ├── LearningPlan.java             # Learning plan entity
│   │   ├── Quiz.java                     # Quiz entity
│   │   ├── QuizQuestion.java             # Quiz question entity
│   │   ├── QuizResult.java               # Quiz result entity
│   │   └── UserProgress.java             # User progress entity
│   ├── services/
│   │   ├── AuthenticationService.java    # User auth & registration
│   │   ├── SkillService.java            # Skill management
│   │   ├── LearningPlanService.java     # Learning plan management
│   │   ├── LearningMaterialService.java # Material management
│   │   ├── QuizService.java             # Quiz and assessment
│   │   └── ProgressService.java         # Progress tracking
│   ├── database/
│   │   ├── DatabaseManager.java         # SQLite database setup
│   │   └── DataSeeder.java              # Sample data initialization
│   └── ui/
│       └── AppController.java           # User interface & main flow
└── skillapp.db                           # SQLite database (auto-created)
```

## 🗄️ Database Schema

### Tables

1. **users** - User account information
2. **skills** - Available skills
3. **skillLevels** - Levels within each skill
4. **learningMaterials** - Articles and videos
5. **learningPlans** - User's learning schedules
6. **quizzes** - Assessments for each level
7. **quizQuestions** - Quiz questions
8. **quizResults** - User's quiz attempts and scores
9. **userProgress** - User's progress per skill

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- SQLite JDBC driver (included in compilation)

### Installation & Setup

1. **Compile the project:**
   ```bash
   javac -d bin src/**/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp bin Main
   ```

3. **First-time setup:**
   - Application automatically creates SQLite database
   - Sample data is seeded on first run
   - You can now register and login

## 📖 User Guide

### Main Menu (Before Login)
1. **Register** - Create a new account
2. **Login** - Login to existing account
3. **Exit** - Close application

### User Menu (After Login)
1. **Browse Skills** - View available skills and enroll
2. **My Learning Progress** - Check progress on all enrolled skills
3. **Start Learning Plan** - Create a personalized learning schedule
4. **Take Quiz** - Test knowledge and unlock next level
5. **View Materials** - Browse articles and video tutorials
6. **Logout** - Sign out

### Workflow Example

```
1. Register with username/email/password
   ↓
2. Login
   ↓
3. Browse available skills (Java, Python, Web Dev, etc.)
   ↓
4. Enroll in a skill
   ↓
5. View learning materials for Level 1
   ↓
6. Create learning plan (1 or 2 weeks)
   ↓
7. Study materials and mark as completed
   ↓
8. Take Level 1 Quiz
   ↓
9. If score ≥ 70%: Promoted to Level 2
   If score < 70%: Retake quiz
   ↓
10. Repeat for next level...
```

## 📊 Sample Data Included

### Skills with Pre-loaded Materials:

**Java Programming (4 levels)**
- Level 1: Java Basics (3 materials + quiz)
- Level 2: OOP Concepts (3 materials + quiz)
- Level 3: Advanced Features (2 materials + quiz)
- Level 4: Java Mastery (2 materials + quiz)

**Python Development (4 levels)**
- Initial setup with basic structure

**Web Development (5 levels)**
- HTML/CSS, JavaScript, Responsive Design, Frameworks, Full Stack

**Machine Learning (3 levels)**
- ML Fundamentals, Algorithms, Deep Learning

Each skill has associated materials (articles/videos) and quizzes.

## 🔧 Key Features Implementation

### Quiz-Based Progression
```
JAVA PROGRAMMING - LEVEL 1 QUIZ
- User takes quiz for current level
- System calculates score
- If score >= passing threshold (70%):
  ✓ User is promoted to next level
  ✓ Progress is updated
- If score < passing threshold:
  ✗ User retakes quiz (can retry unlimited times)
```

### Progress Tracking
```
java
- Overall Progress = (Completed Materials / Total Materials) * 100
- Auto-increments with each completed material
- Caps at 100% when all materials done
- Includes timestamps for learning activity
```

### Learning Plan Generation
```
java
- User selects skill and duration (1 or 2 weeks)
- System calculates materials per week
- Creates personalized schedule
- Example:
  Week 1 (Days 1-7): Study 2 materials
  Week 2 (Days 8-14): Study 2 materials
```

## 🔐 Security Considerations

### Current Implementation
- Basic login/registration system
- Password stored (in production, should be hashed using BCrypt/Argon2)

### Recommendations for Production
- Implement password hashing
- Add email verification
- Session management
- Role-based access control (Admin, Instructor, Student)
- SQL injection prevention (already using PreparedStatements)

## 🛠️ Future Enhancements

1. **Admin Dashboard**
   - Add/edit skills and materials
   - Create custom quizzes
   - Monitor student progress

2. **Advanced Features**
   - User-generated content and discussions
   - Peer learning and mentorship
   - Achievement badges and certifications
   - Leaderboards

3. **UI Improvements**
   - Web-based interface (Spring Boot + React/Vue)
   - Mobile app (Android/iOS)
   - More interactive visualizations

4. **Analytics**
   - Learning analytics dashboard
   - Recommended learning paths
   - Performance predictions

5. **Integration**
   - YouTube API for video content
   - Slack notifications
   - Calendar synchronization

## 📝 Example Usage

### Registering a User
```
Enter username: john_doe
Enter email: john@example.com
Enter password: secure_pass123
Enter full name: John Doe
✓ User registered successfully!
```

### Taking a Quiz
```
Question 1/5
Which keyword is used to create a class in Java?
  A) function
  B) class
  C) object
  D) interface
Your answer (A/B/C/D): B

...

Quiz Result:
Correct Answers: 4/5
Score: 80%
Status: ✓ PASSED

🎉 Congratulations! You passed the quiz!
Promote to next level? (yes/no): yes
✓ You have been promoted to the next level!
```

## 🐛 Troubleshooting

### Database Issues
- Delete `skillapp.db` to reset database
- Ensure SQLite JDBC is in classpath

### Compilation Errors
- Verify Java version is 8+
- Check all package declarations are correct
- Ensure all imports are present

### Runtime Issues
- Verify database directory has write permissions
- Check console output for detailed error messages

## 📄 License

This project is for educational purposes.

## 📞 Support

For issues or questions, please refer to the inline code documentation and comments throughout the codebase.

---

**Version:** 1.0.0  
**Last Updated:** May 2026  
**Status:** Production Ready (with recommended security enhancements)

