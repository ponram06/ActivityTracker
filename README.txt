===============================================
           GOAL TRACKER - README
===============================================

PROJECT OVERVIEW:
Goal Tracker is a simple Java Swing desktop application that helps users set goals, 
track their progress, and stay motivated. This project demonstrates fundamental Java 
concepts including OOP, GUI development, file handling, threading, and more.

===============================================
SOFTWARE REQUIREMENTS:
===============================================
- Java JDK 8 or above
- Any IDE (Eclipse, IntelliJ IDEA, VS Code, Windsurf)
- Operating System: Windows, macOS, or Linux

===============================================
PROJECT STRUCTURE:
===============================================
GoalTracker/
│
├── src/
│   ├── main/
│   │   └── GoalTrackerApp.java          # Main application entry point
│   │
│   ├── model/
│   │   ├── Goal.java                    # Goal data model
│   │   └── User.java                    # User data model
│   │
│   ├── gui/
│   │   ├── MainMenuFrame.java           # Main menu window
│   │   ├── AddGoalFrame.java            # Add new goal window
│   │   ├── ViewGoalsFrame.java          # View all goals window
│   │   ├── UpdateProgressFrame.java     # Update progress window
│   │   ├── FeedbackFrame.java           # Feedback and motivation window
│   │   └── ReportFrame.java             # Generate reports window
│   │
│   ├── services/
│   │   ├── GoalService.java             # Goal management service
│   │   ├── FeedbackSystem.java          # Feedback and motivation system
│   │   └── ReportGenerator.java         # Report generation service
│   │
│   ├── utils/
│   │   ├── FileUtils.java               # File handling utilities
│   │   └── MathUtils.java               # Mathematical utility functions
│   │
│   └── threads/
│       └── MotivationThread.java        # Background motivation thread
│
├── goals.txt                            # Auto-generated goals data file
├── report.txt                           # Auto-generated report file
└── README.txt                           # This file

===============================================
HOW TO COMPILE AND RUN:
===============================================

METHOD 1 - Using Command Line:
1. Open terminal/command prompt
2. Navigate to the GoalTracker directory
3. Compile: javac -d . src/main/*.java src/model/*.java src/services/*.java src/utils/*.java src/gui/*.java src/threads/*.java
4. Run: java main.GoalTrackerApp

METHOD 2 - Using IDE:
1. Open your IDE (Eclipse, IntelliJ, VS Code, etc.)
2. Import the GoalTracker project
3. Set src/ as the source folder
4. Run GoalTrackerApp.java as the main class

===============================================
FEATURES:
===============================================

🎯 GOAL MANAGEMENT:
- Add new goals with categories (Fitness, Study, Productivity, etc.)
- Set target values for each goal
- View all goals in a formatted table
- Update progress for existing goals
- Automatic data persistence to file

💬 FEEDBACK SYSTEM:
- Get motivational feedback based on progress
- View overall progress summary
- Random motivational quotes
- Category-wise progress breakdown

📊 REPORTING:
- Generate detailed progress reports
- Save reports to text files
- View completion statistics
- Track average progress across all goals

✨ ADDITIONAL FEATURES:
- Background motivation thread (shows quotes every 30 seconds)
- Modern GUI with color-coded progress indicators
- Input validation and error handling
- Automatic file backup functionality

===============================================
JAVA CONCEPTS DEMONSTRATED:
===============================================

✅ Classes and Objects: Goal, User, and service classes
✅ Encapsulation: Private fields with getters/setters
✅ Inheritance: GUI classes extending JFrame
✅ Interfaces: FeedbackProvider, ReportProvider interfaces
✅ Exception Handling: Try-catch blocks throughout the application
✅ Threads: MotivationThread for background processing
✅ File Handling: Reading/writing goals and reports to files
✅ Collections: ArrayList for storing multiple goals
✅ Swing GUI: Complete desktop application interface

===============================================
USER GUIDE:
===============================================

1. STARTING THE APPLICATION:
   - Run GoalTrackerApp.java
   - A splash screen will appear, followed by the main menu

2. ADDING GOALS:
   - Click "Add New Goal"
   - Enter goal name, select category, and set target value
   - Click "Add Goal" to save

3. VIEWING GOALS:
   - Click "View Goals" to see all your goals in a table
   - Progress is color-coded (red < 30%, orange 30-70%, green > 70%)

4. UPDATING PROGRESS:
   - Click "Update Progress"
   - Select a goal from the dropdown
   - Enter new progress value and click "Update Progress"

5. GETTING FEEDBACK:
   - Click "Get Feedback"
   - Choose specific goal feedback or overall progress
   - Get random motivational quotes

6. GENERATING REPORTS:
   - Click "Generate Report"
   - View detailed statistics and progress breakdown
   - Save report to file for future reference

===============================================
FILE STORAGE:
===============================================

The application automatically creates and manages these files:
- goals.txt: Stores all your goals and progress data
- report.txt: Contains the latest generated report
- goals_backup_[timestamp].txt: Automatic backups (when available)

Data Format in goals.txt:
GoalName|Category|Target|Progress

Example:
Learn Java|Study|100.0|75.0
Morning Exercise|Fitness|30.0|20.0

===============================================
TROUBLESHOOTING:
===============================================

PROBLEM: Application won't start
SOLUTION: Ensure Java JDK 8+ is installed and JAVA_HOME is set correctly

PROBLEM: Goals not saving
SOLUTION: Check file permissions in the application directory

PROBLEM: Motivation thread not working
SOLUTION: The thread runs every 30 seconds - wait for the first message

PROBLEM: GUI looks different on different systems
SOLUTION: This is normal - the app uses system look and feel

===============================================
CUSTOMIZATION:
===============================================

You can easily customize:
- Motivation quotes in FeedbackSystem.java
- Colors and themes in GUI classes
- Motivation thread interval in MotivationThread.java
- Goal categories in AddGoalFrame.java
- Report format in ReportGenerator.java

===============================================
LEARNING OUTCOMES:
===============================================

After studying this project, you will understand:
- How to build complete desktop applications with Java Swing
- Object-oriented programming principles in practice
- File I/O operations and data persistence
- Multi-threading in GUI applications
- Exception handling and input validation
- MVC (Model-View-Controller) architecture patterns
- Event-driven programming with ActionListeners

===============================================
FUTURE ENHANCEMENTS:
===============================================

Possible improvements for advanced learners:
- Database integration (SQLite/MySQL)
- Goal deadlines and reminders
- Charts and graphs for progress visualization
- Export to PDF/Excel functionality
- User authentication and multiple user support
- Goal sharing and social features
- Mobile app companion

===============================================
AUTHOR INFORMATION:
===============================================

This is an educational project designed for Java beginners.
It covers all fundamental Java concepts in a practical, 
real-world application context.

For questions or improvements, feel free to modify and enhance
the code according to your learning needs.

Happy coding and goal tracking! 🎯✨

===============================================
VERSION: 1.0
LAST UPDATED: 2024
===============================================
