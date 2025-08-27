# 📈 Habit Tracker - Java Console Application

A comprehensive console-based habit tracking application built in Java that empowers users to cultivate and sustain positive habits through daily progress monitoring. This project demonstrates fundamental programming principles including Object-Oriented Programming (OOP), file handling, modular design, and interactive console-based user engagement.

**Developed by:** Josna Jojen | **Roll No:** 1032221104 | **Class:** T.Y. B.Tech

## 🎬 Demo

Interactive demo showing the colorful progress bars and user interface!

https://github.com/user-attachments/assets/1fa4a0e3-3480-4db1-bb56-4c4f62151660


## ✨ Features

- 🎯 **Complete Habit Management**: Create, edit, remove, and organize daily habits
- 📊 **Goal Setting & Tracking**: Set completion goals and monitor progress with mathematical precision
- ✅ **Daily Progress Monitoring**: Mark habits as completed and track overall completion statistics
- 🎨 **Visual Progress Indicators**: Colored progress bars with dynamic color coding based on completion percentage
- 💾 **Persistent Data Storage**: Automatic save/load functionality using structured text file format
- 🔄 **Daily Status Management**: Reset all habits for new day tracking
- 🌈 **Enhanced Console UI**: ANSI color-coded interface with formatted habit cards
- 📱 **User-Friendly Navigation**: Intuitive menu system with input validation

## 🚀 Quick Start

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher
- **Operating System**: Windows, macOS, or Linux (cross-platform compatible)
- **IDE**: VS Code, IntelliJ IDEA, or any Java-compatible development environment (optional)

### Running the Application

1. **Clone the repository:**
```bash
git clone https://github.com/yourusername/habit-tracker-java.git
cd habit-tracker-java
```

2. **Compile the Java files:**
```bash
javac *.java
```

3. **Run the application:**
```bash
java Main
```

### Alternative: One-command execution
```bash
javac *.java && java Main
```

## 🎮 How to Use

### Main Menu Options:
1. **Add Habit** - Create new habits for tracking
2. **Set Goal for Habit** - Define target completion counts
3. **Mark Habit Completed** - Update daily completion status
4. **Reset Daily Status** - Start fresh for a new day
5. **Edit Habit** - Modify existing habit names
6. **Remove Habit** - Delete habits from tracker
7. **View All Habits** - Display formatted progress overview
8. **Exit** - Save data and close application

### Sample Workflow:
1. Launch the application and see the main menu
2. Add a habit (e.g., "Drink Water")
3. Set a goal (e.g., 8 glasses per day)
4. Mark as completed when you finish the habit
5. View progress with colorful visual indicators
6. Reset daily status at the start of each new day

## 📱 User Interface Preview

```
==============================
        Habit Tracker
==============================

+------------------------------+
|  1. WATER                    |
| Progress:                    |
| [########--] 80%             |
| Completed:    4 /    5       |
| Completed Today: Yes         |
+------------------------------+

+------------------------------+
|  2. EXERCISE                 |
| Progress:                    |
| [####------] 40%             |
| Completed:    2 /    5       |
| Completed Today: No          |
+------------------------------+
```

## 🏗️ Technical Architecture

### Technology Stack
- **Programming Language**: Java
- **User Interface**: Command-Line Interface (CLI) with ANSI color support
- **Data Storage**: Plain text file storage (`Habits.txt`)
- **Architecture Pattern**: Object-Oriented Programming with modular component design

### System Architecture
The application follows a component-based architecture with clear separation of concerns:
- Modular class design with specific responsibilities
- File-based data persistence layer
- Console UI abstraction with enhanced visual feedback
- Input validation and error handling mechanisms

## 📁 Project Structure & Module Description

```
habit-tracker-java/
├── Main.java              # Entry point and user interaction logic
├── HabitTracker.java      # Core habit management and persistence
├── Habit.java             # Habit model with data operations
├── ConsoleUI.java         # Enhanced console interface utilities
├── Habits.txt             # Persistent data storage (auto-generated)
└── README.md              # Project documentation
```

### Core Modules:

#### 🎯 `Habit.java` - Data Model
**Purpose**: Blueprint for creating Habit objects with comprehensive data management

**Key Attributes**:
- `name`: String representing the habit name
- `isCompleted`: Boolean indicating daily completion status
- `goalCount`: Integer specifying target completion count
- `completedCount`: Integer tracking total completions

**Key Methods**:
- `toggleCompleted()`: Updates completion status and increments counter
- `getCompletionPercentage()`: Calculates progress using formula: `(completedCount / goalCount) × 100%`
- `toDataString()` & `fromDataString()`: Data serialization for file persistence

#### 🎛️ `HabitTracker.java` - Core Management
**Purpose**: Central hub for all habit operations and data persistence

**Functionalities**:
- **CRUD Operations**: Create, Read, Update, Delete habits
- **Goal Management**: Set and modify completion targets
- **Progress Tracking**: Monitor daily and overall completion status
- **Data Persistence**: Save/load operations with `Habits.txt` file
- **Batch Operations**: Reset all habits for daily cycling

#### 🎨 `ConsoleUI.java` - User Interface
**Purpose**: Enhanced console presentation with visual feedback

**Features**:
- **ANSI Color Coding**: Dynamic color system for progress indication
- **Formatted Output**: Professional habit card display with borders
- **Progress Visualization**: Graphical progress bars with percentage indicators
- **Status Messages**: Color-coded success, error, and informational messages

#### 🚀 `Main.java` - Application Controller
**Purpose**: Entry point and user interaction management

**Responsibilities**:
- **Menu System**: Interactive navigation with input validation
- **User Input Processing**: Scanner-based input handling with error management
- **Application Flow**: Coordinated interaction between all system components
- **Session Management**: Data loading on startup and saving on exit

## 💾 Data Management

### Storage Format
Habits are persisted in `Habits.txt` using semicolon-separated values:
```
HabitName;completedCount;goalCount
```

### Sample Data:
```
WATER;4;5
EXERCISE;2;7
READ;15;21
MEDITATION;3;10
```

### Data Operations:
- **Automatic Loading**: Data restored on application startup
- **Real-time Saving**: Progress automatically saved on exit
- **Format Validation**: Robust parsing with error handling
- **Data Integrity**: Consistent format maintenance across sessions

## 🎨 Visual Design System

### Color Coding Logic:
- 🟢 **Green**: Excellent progress (75%+ completion)
- 🔵 **Cyan**: Good progress (40-74% completion)  
- 🟡 **Yellow**: Moderate progress (20-39% completion)
- 🔴 **Red**: Low progress (<20% completion)

### Progress Bar Algorithm:
The visual progress indicator uses a 10-character bar system where each character represents 10% completion, providing immediate visual feedback on habit achievement status.

## 🚀 Installation & Deployment

### Development Environment Setup:
```bash
# Clone repository
git clone [repository-url]
cd habit-tracker-java

# Compile source files
javac *.java

# Execute application
java Main
```

### System Requirements:
- **Minimum Java Version**: JDK 8+
- **Memory Requirements**: 64MB RAM minimum
- **Storage**: 10MB available disk space
- **Terminal**: ANSI color support recommended

## 🔧 Technical Considerations

### Scalability Features:
- **Modular Architecture**: Easy component extension and modification
- **File-based Storage**: Simple yet effective data persistence
- **Memory Efficiency**: Lightweight design suitable for resource-constrained environments

### Security Implementation:
- **Input Validation**: Comprehensive user input sanitization
- **File Access Control**: Secure file read/write operations
- **Error Handling**: Graceful degradation with informative error messages

### Performance Optimization:
- **Efficient Data Structures**: ArrayList-based habit storage for optimal access
- **Minimal Resource Usage**: Console-based interface with low system overhead
- **Fast File Operations**: Streamlined save/load mechanisms

## 🔮 Future Development Roadmap

### Short-Term Enhancements:
- [ ] User authentication system integration
- [ ] Habit categorization and filtering capabilities
- [ ] Data export/import functionality (CSV, JSON)
- [ ] Advanced search and sorting features
- [ ] Theme customization (light/dark modes)

### Medium-Term Features:
- [ ] Habit streak tracking and analysis
- [ ] Weekly/monthly progress reports with statistics
- [ ] Push notification system for habit reminders
- [ ] Achievement badges and gamification elements
- [ ] Multi-user profile management

### Long-Term Vision:
- [ ] **Graphical User Interface**: JavaFX/Swing-based desktop application
- [ ] **Cloud Integration**: Database connectivity with cloud synchronization
- [ ] **Mobile Applications**: Native Android/iOS companion apps
- [ ] **Analytics Dashboard**: Advanced statistics and trend analysis
- [ ] **Social Features**: Friend connections and community challenges
- [ ] **AI Integration**: Smart habit suggestions and personalized recommendations

## 🤝 Contributing

We welcome contributions from the development community! Here's how you can help:

1. **Fork the repository** and create your feature branch
2. **Follow coding standards** and maintain consistent documentation
3. **Test thoroughly** before submitting pull requests
4. **Update documentation** for any new features or changes

```bash
git checkout -b feature/amazing-enhancement
git commit -m 'Add comprehensive new feature'
git push origin feature/amazing-enhancement
```

## 📊 Project Impact & Learning Outcomes

This project successfully demonstrates:
- **Object-Oriented Design Principles**: Encapsulation, modularity, and clean code practices
- **File I/O Operations**: Robust data persistence and retrieval mechanisms
- **User Interface Design**: Thoughtful console-based interaction patterns
- **Software Engineering**: Complete development lifecycle from design to implementation

## 🎓 Academic Context

**Course Integration**: This project serves as a practical demonstration of core computer science concepts including data structures, algorithms, file handling, and software design patterns. It bridges theoretical knowledge with real-world application development.

**Skill Development**: Enhances proficiency in Java programming, problem-solving methodologies, and software architecture principles essential for professional software development.

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 About the Developer

**Josna Jojen**  
Roll Number: 1032221104  
Class: T.Y. B.Tech  

*Building practical solutions through code, one habit at a time.* 🌱

---

**Ready to build better habits? Clone, compile, and start tracking your progress today!** ⭐
