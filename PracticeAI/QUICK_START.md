# 🚀 Quick Start Guide - Skill Development Learning Platform

## ⚡ 5-Minute Setup

### Step 1: Download Java (if not installed)
- Download Java 11 or higher from oracle.com or adoptopenjdk.net
- Verify installation:
  ```bash
  java -version
  ```

### Step 2: Run the Application

**Windows:**
```cmd
cd path\to\PracticeAI
build_and_run.bat
```

**Linux/Mac:**
```bash
cd path/to/PracticeAI
chmod +x build_and_run.sh
./build_and_run.sh
```

### Step 3: Create Your Account
```
Main Menu → Choose Option 1 (Register)
Enter username: your_username
Enter email: your_email@example.com
Enter password: your_password
Enter full name: Your Name
```

### Step 4: Login
```
Main Menu → Choose Option 2 (Login)
Enter username: your_username
Enter password: your_password
```

### Step 5: Start Learning!
```
User Menu → Option 1: Browse Skills
    → Select Java Programming (ID: 1)
    → Option 3: Start Learning Plan
    → Select Java Programming (ID: 1)
    → Choose duration: 1 week or 2 weeks
```

---

## 📱 Main Menu Options Explained

### Before Login
| Option | What it does |
|--------|------------|
| 1 | Register a new account |
| 2 | Login to existing account |
| 3 | Exit application |

### After Login
| Option | What it does |
|--------|------------|
| 1 | Browse all available skills and enroll |
| 2 | View your current progress on all skills |
| 3 | Create a personalized learning plan |
| 4 | Take a quiz for your current level |
| 5 | View learning materials (articles & videos) |
| 6 | Logout and return to main menu |

---

## 🎓 Typical Learning Session

### Session 1: Study Materials
```
Login
  ↓
User Menu → Option 5: View Materials
  ↓
Select Java Programming skill
  ↓
Review articles and videos for current level
  ↓
Mark material as completed
  ↓
Progress updated automatically
```

### Session 2: Take Quiz
```
Login
  ↓
User Menu → Option 4: Take Quiz
  ↓
Select Java Programming skill
  ↓
Answer 5-10 multiple choice questions
  ↓
View your score:
  • ≥70%: ✓ PASSED - Option to advance to next level
  • <70%: ✗ FAILED - Try again later
```

### Session 3: Check Progress
```
Login
  ↓
User Menu → Option 2: My Learning Progress
  ↓
See:
  • Current level (e.g., Level 2 of 4)
  • Progress percentage (e.g., 50%)
  • Materials completed (e.g., 5)
```

---

## 🎯 Available Skills to Learn

### 1. Java Programming ⭐ (Recommended for beginners)
- **Level 1:** Java Basics - Variables, syntax, loops
- **Level 2:** Object-Oriented Programming - Classes, inheritance
- **Level 3:** Advanced Features - Exceptions, collections
- **Level 4:** Java Mastery - Design patterns, best practices

### 2. Python Development
- **Level 1-4:** Python fundamentals to advanced frameworks

### 3. Web Development
- **Level 1-5:** HTML/CSS → JavaScript → Frameworks → Full Stack

### 4. Machine Learning
- **Level 1-3:** ML fundamentals → Algorithms → Deep Learning

---

## 📊 Understanding Your Progress

### Progress Bar Calculation
```
Progress % = (Materials Completed / Total Materials) × 100

Example:
Total materials in Level 1: 5
Materials completed: 3
Progress: (3/5) × 100 = 60%
```

### Level Unlocking
```
To unlock Level 2:
1. Complete all Level 1 materials ✓
2. Take Level 1 Quiz
3. Score ≥ 70% ✓
4. Accept promotion ✓ → Level 2 Unlocked!
```

---

## ❓ Frequently Asked Questions

### Q: Can I take a quiz multiple times?
**A:** Yes! You can retake quizzes unlimited times until you pass.

### Q: What if I don't reach 70% on a quiz?
**A:** You can retake it immediately or later. Study the materials again and try again.

### Q: Can I reset my progress?
**A:** Delete the `skillapp.db` file to reset all data and start fresh.

### Q: Can I enroll in multiple skills?
**A:** Yes! Go to "Browse Skills" and enroll in as many as you want.

### Q: How long should each level take?
**A:** The system provides 1-week or 2-week learning plans based on your preference.

### Q: Are materials required before taking a quiz?
**A:** Not enforced by the system, but recommended! Study materials first for best results.

### Q: Can I change my learning duration after starting?
**A:** Create a new learning plan with your preferred duration.

### Q: Is my progress saved?
**A:** Yes! Everything is saved to the database automatically.

---

## 🔥 Pro Tips

### Tip 1: Follow the Learning Plan
- Don't skip materials
- Follow the suggested schedule
- Complete one level before moving to next

### Tip 2: Take Notes While Studying
- Materials provide reference links
- External resources help reinforce concepts
- Build a learning journal

### Tip 3: Review Before Quiz
- Quiz questions test material understanding
- Review weak areas before attempting quiz
- First attempt passing rate is important for motivation

### Tip 4: Track Your Progress
- Check "My Learning Progress" regularly
- Monitor your percentage completion
- Celebrate level completions!

### Tip 5: Multi-Skill Learning
- Don't try too many skills simultaneously
- Focus on 1-2 skills initially
- Build momentum with success

---

## 🛠️ Troubleshooting

### Issue: "Database connection failed"
**Solution:** 
- Ensure Java is installed correctly
- Check write permissions in the application folder
- Try running as administrator (Windows)

### Issue: "Invalid username or password"
**Solution:**
- Case-sensitive login (check capitalization)
- Verify correct username during registration
- Try registering a new account

### Issue: "No materials available"
**Solution:**
- Materials are pre-loaded for Java skill
- New skills need materials added (Admin panel)
- Try Java Programming (Skill ID: 1)

### Issue: "Quiz not available"
**Solution:**
- Quizzes are pre-created for Java levels
- Only available for current level
- Other skills need quizzes added

### Issue: Can't compile/run
**Solution:**
```bash
# Try manual compilation
javac -d bin src\*.java src\models\*.java src\services\*.java src\database\*.java src\ui\*.java
java -cp bin Main
```

---

## 📞 Getting Help

### Resources
1. **README.md** - Full feature documentation
2. **DEPLOYMENT_GUIDE.md** - Technical setup details
3. **IMPLEMENTATION_SUMMARY.md** - Architecture overview
4. **This Guide** - Quick reference

### Review Code Documentation
- All Java files have inline comments
- Services have method documentation
- Database queries are well-structured

---

## 🎓 Learning Recommendations

### For Complete Beginners
1. Start with Java Programming
2. Spend 1-2 weeks per level
3. Complete all materials before quiz
4. Don't rush - understanding matters

### For Experienced Developers
1. Try Web Development (5 levels)
2. Use 1-week plans for faster progression
3. Review materials quickly before quiz
4. Challenge yourself with harder content

### For Career Changers
1. Start with Python (versatile, growing)
2. Then move to Web Development
3. Finally explore Machine Learning
4. Use these skills for projects

---

## 🚀 Next Steps After Learning

1. **Create Projects** - Use your learned skills
2. **Build Portfolio** - Showcase your work
3. **Get Certified** - Complete all levels
4. **Share Knowledge** - Teach others
5. **Stay Updated** - Continuous learning

---

## ✅ Checklist for First Use

- [ ] Java installed and verified
- [ ] Application downloaded
- [ ] build_and_run script executed
- [ ] Registered new account
- [ ] Logged in successfully
- [ ] Browsed available skills
- [ ] Enrolled in Java Programming
- [ ] Created learning plan
- [ ] Viewed learning materials
- [ ] Took a quiz
- [ ] Checked progress

**Once all checked ✓ - You're ready to start learning!**

---

## 📊 Platform Statistics

- **4 Skills** available
- **13 Total Levels** across all skills
- **20+ Learning Materials** (articles & videos)
- **4 Pre-built Quizzes** with sample questions
- **Unlimited Users** can register
- **Unlimited Attempts** per quiz

---

## 💡 Remember

> "Learning is a journey, not a destination. 
> Each quiz passed is a victory.
> Each level completed is progress.
> Keep learning, never stop growing!"

---

**Now go ahead and start your learning journey! 🚀📚**

Questions? Check DEPLOYMENT_GUIDE.md for technical details or README.md for full feature list.

Happy Learning! 🎉

