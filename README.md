# Project Report: Habit Tracker – A Java Console-Based Application

**Submitted By:** Josna Jojen
**Roll Number:** 1032221104

**Class:** T.Y. B.Tech
**Date of Submission:** April 21, 2025

## 1. Introduction

This project, titled "Habit Tracker Application," has been developed using the Java programming language. Its primary objective is to empower users to cultivate and sustain positive habits by diligently monitoring their daily progress. The application's design prioritizes simplicity, clarity, and ease of use. It serves as a practical demonstration of fundamental programming principles, including Object-Oriented Programming (OOP), file handling, modular design, and interactive user engagement through a console-based interface.

## 2. Objectives

The core objectives of this project are as follows:

* To develop a user-friendly and functional habit-tracking application leveraging the Java programming language.
* To enable users to seamlessly create, modify, and organize their daily habits.
* To provide clear, console-based visual feedback on the user's progress in achieving their habit goals.
* To ensure data persistence across user sessions through effective file handling mechanisms.
* To implement the application following clean code principles and a modular programming approach for maintainability and scalability.

## 3. System Requirements

The following are the system requirements for running and developing this Habit Tracker application:

* **Programming Language:** Java
* **Integrated Development Environment (IDE):** VS Code (or any other Java-compatible IDE)
* **Data Storage:** Text file storage for saving and loading user habit data.
* **User Interface:** Command-Line Interface (CLI) for direct user interaction.
* **Operating System:** Windows (compatible with any platform supporting Java execution).

## 4. Module Description

The Habit Tracker application is structured into four key modules, each with specific responsibilities:

### 4.1 `Habit.java`

This class serves as the blueprint for creating `Habit` objects.

**Attributes:**

* `name`: A `String` representing the name of the habit.
* `isCompleted`: A `boolean` indicating whether the habit has been completed for the current day.
* `goalCount`: An `int` specifying the target number of times the habit should be completed.
* `completedCount`: An `int` tracking the number of times the habit has been completed overall.

**Key Methods:**

* `toggleCompleted()`: This method updates the daily completion status (`isCompleted`) and increments the `completedCount` if the habit was not already completed.
* `resetDailyStatus()`: This method resets the `isCompleted` status to `false` for the beginning of a new day.
* `getCompletionPercentage()`: This method calculates and returns the completion percentage as a `double` based on `completedCount` and `goalCount`. The formula is:
    $$\text{Completion Percentage} = \frac{\text{completedCount}}{\text{goalCount}} \times 100\%$$
* `toDataString()`: This method converts the habit's attributes into a formatted `String` suitable for saving to the data file. The format is `HabitName;completedCount;goalCount`.
* `fromDataString(String data)`: This static method takes a data `String` (in the format produced by `toDataString()`) and creates a new `Habit` object, populating its attributes from the parsed data.

### 4.2 `HabitTracker.java`

This class manages all the operations related to habits and handles the persistence of habit data.

**Functionalities:**

* **Add Habit:** Provides functionality to create and add new `Habit` objects to the tracker.
* **Remove Habit:** Allows users to remove existing habits from the tracker.
* **Edit Habit:** Enables users to modify the name of an existing habit.
* **Set Goal:** Permits users to define or update the `goalCount` for a specific habit.
* **Toggle Completion:** Allows users to mark a habit as completed for the current day, updating the `isCompleted` status and `completedCount`.
* **Reset Daily Status:** Iterates through all tracked habits and calls the `resetDailyStatus()` method for each.
* **Save Habits:** Writes the data of all currently tracked habits to the `Habits.txt` file using the `toDataString()` method of the `Habit` class.
* **Load Habits:** Reads habit data from the `Habits.txt` file, parses each line using the `fromDataString()` method of the `Habit` class, and populates the tracker with the loaded habits.
* **Display All Habits:** Utilizes the `ConsoleUI` class to display all the tracked habits in a visually organized format.

### 4.3 `Main.java`

This is the entry point of the application and contains the main program logic for user interaction.

**Functionalities:**

* **Display Menu:** Presents a clear and navigable menu of available actions to the user.
* **Read Input:** Uses the `Scanner` class to read user input from the console.
* **Perform Actions:** Based on the user's input, calls the appropriate methods in the `HabitTracker` class to perform actions such as adding, editing, removing, and viewing habits.
* **Input Validation:** Implements basic input validation to ensure the application handles user input safely and gracefully, preventing crashes due to incorrect data types or invalid choices.
* **Save on Exit:** Ensures that the current habit data is saved to the `Habits.txt` file before the application terminates, preserving the user's progress.

### 4.4 `ConsoleUI.java`

This class is responsible for providing a visually enhanced console-based user interface.

**Features:**

* **ANSI Color Coding:** Employs ANSI escape codes to add color to console messages (e.g., green for success, red for errors, yellow for warnings, blue for information), improving readability and user experience.
* **Habit Cards:** Displays each habit in a distinct "card" format using border characters, making it easier to distinguish between different habits.
* **Progress Bar:** For each habit, a visual progress bar is displayed, indicating the completion percentage. The color of the progress bar dynamically changes based on the completion level, providing immediate visual feedback on progress.

## 5. Data Storage Format

The Habit Tracker application persists user data in a plain text file named `Habits.txt`. Each line in this file represents a single habit and follows a specific semicolon-separated format:
Markdown

# Project Report: Habit Tracker – A Java Console-Based Application

**Submitted By:** Josna Jojen
**Roll Number:** 1032221104
**Class:** T.Y. B.Tech
**Date of Submission:** April 21, 2025

## 1. Introduction

This project, titled "Habit Tracker Application," has been developed using the Java programming language. Its primary objective is to empower users to cultivate and sustain positive habits by diligently monitoring their daily progress. The application's design prioritizes simplicity, clarity, and ease of use. It serves as a practical demonstration of fundamental programming principles, including Object-Oriented Programming (OOP), file handling, modular design, and interactive user engagement through a console-based interface.

## 2. Objectives

The core objectives of this project are as follows:

* To develop a user-friendly and functional habit-tracking application leveraging the Java programming language.
* To enable users to seamlessly create, modify, and organize their daily habits.
* To provide clear, console-based visual feedback on the user's progress in achieving their habit goals.
* To ensure data persistence across user sessions through effective file handling mechanisms.
* To implement the application following clean code principles and a modular programming approach for maintainability and scalability.

## 3. System Requirements

The following are the system requirements for running and developing this Habit Tracker application:

* **Programming Language:** Java
* **Integrated Development Environment (IDE):** VS Code (or any other Java-compatible IDE)
* **Data Storage:** Text file storage for saving and loading user habit data.
* **User Interface:** Command-Line Interface (CLI) for direct user interaction.
* **Operating System:** Windows (compatible with any platform supporting Java execution).

## 4. Module Description

The Habit Tracker application is structured into four key modules, each with specific responsibilities:

### 4.1 `Habit.java`

This class serves as the blueprint for creating `Habit` objects.

**Attributes:**

* `name`: A `String` representing the name of the habit.
* `isCompleted`: A `boolean` indicating whether the habit has been completed for the current day.
* `goalCount`: An `int` specifying the target number of times the habit should be completed.
* `completedCount`: An `int` tracking the number of times the habit has been completed overall.

**Key Methods:**

* `toggleCompleted()`: This method updates the daily completion status (`isCompleted`) and increments the `completedCount` if the habit was not already completed.
* `resetDailyStatus()`: This method resets the `isCompleted` status to `false` for the beginning of a new day.
* `getCompletionPercentage()`: This method calculates and returns the completion percentage as a `double` based on `completedCount` and `goalCount`. The formula is:
    $$\text{Completion Percentage} = \frac{\text{completedCount}}{\text{goalCount}} \times 100\%$$
* `toDataString()`: This method converts the habit's attributes into a formatted `String` suitable for saving to the data file. The format is `HabitName;completedCount;goalCount`.
* `fromDataString(String data)`: This static method takes a data `String` (in the format produced by `toDataString()`) and creates a new `Habit` object, populating its attributes from the parsed data.

### 4.2 `HabitTracker.java`

This class manages all the operations related to habits and handles the persistence of habit data.

**Functionalities:**

* **Add Habit:** Provides functionality to create and add new `Habit` objects to the tracker.
* **Remove Habit:** Allows users to remove existing habits from the tracker.
* **Edit Habit:** Enables users to modify the name of an existing habit.
* **Set Goal:** Permits users to define or update the `goalCount` for a specific habit.
* **Toggle Completion:** Allows users to mark a habit as completed for the current day, updating the `isCompleted` status and `completedCount`.
* **Reset Daily Status:** Iterates through all tracked habits and calls the `resetDailyStatus()` method for each.
* **Save Habits:** Writes the data of all currently tracked habits to the `Habits.txt` file using the `toDataString()` method of the `Habit` class.
* **Load Habits:** Reads habit data from the `Habits.txt` file, parses each line using the `fromDataString()` method of the `Habit` class, and populates the tracker with the loaded habits.
* **Display All Habits:** Utilizes the `ConsoleUI` class to display all the tracked habits in a visually organized format.

### 4.3 `Main.java`

This is the entry point of the application and contains the main program logic for user interaction.

**Functionalities:**

* **Display Menu:** Presents a clear and navigable menu of available actions to the user.
* **Read Input:** Uses the `Scanner` class to read user input from the console.
* **Perform Actions:** Based on the user's input, calls the appropriate methods in the `HabitTracker` class to perform actions such as adding, editing, removing, and viewing habits.
* **Input Validation:** Implements basic input validation to ensure the application handles user input safely and gracefully, preventing crashes due to incorrect data types or invalid choices.
* **Save on Exit:** Ensures that the current habit data is saved to the `Habits.txt` file before the application terminates, preserving the user's progress.

### 4.4 `ConsoleUI.java`

This class is responsible for providing a visually enhanced console-based user interface.

**Features:**

* **ANSI Color Coding:** Employs ANSI escape codes to add color to console messages (e.g., green for success, red for errors, yellow for warnings, blue for information), improving readability and user experience.
* **Habit Cards:** Displays each habit in a distinct "card" format using border characters, making it easier to distinguish between different habits.
* **Progress Bar:** For each habit, a visual progress bar is displayed, indicating the completion percentage. The color of the progress bar dynamically changes based on the completion level, providing immediate visual feedback on progress.

## 5. Data Storage Format

The Habit Tracker application persists user data in a plain text file named `Habits.txt`. Each line in this file represents a single habit and follows a specific semicolon-separated format:

HabitName;completedCount;goalCount


**Example:**

Drink Water;6;10
Exercise;3;7
Read;15;21


This simple format allows for easy saving and loading of habit data, ensuring that user progress is retained between application sessions.

## 6. Features

The Habit Tracker application offers the following key features to help users manage their habits effectively:

* **Add Habit:** Users can create new habits by providing a name.
* **Edit Habit:** Users can modify the name of an existing habit.
* **Set Goal:** Users can define the desired number of times a habit should be completed (the `goalCount`).
* **Mark Completed:** Users can update the status of a habit as completed for the current day, incrementing the completion count.
* **Reset Daily Status:** Users can reset the daily completion status of all their habits, typically done at the start of a new day.
* **Remove Habit:** Users can delete a habit from their tracking list.
* **View All Habits:** Users can view a well-formatted display of all their tracked habits, including their current completion status and progress towards their goals (visualized with progress bars).
* **Save & Load:** The application automatically saves the current habit data to the `Habits.txt` file upon exit and loads the data from the file when the application is launched, ensuring data persistence.

## 7. Conclusion

The Habit Tracker project successfully implements a functional and user-friendly console-based application for tracking daily habits. It effectively demonstrates the application of fundamental Java programming concepts, including object-oriented design, console-based user interaction, and persistent data management through file handling. The project highlights the importance of clean code practices and modular design in creating maintainable software. By providing a structured way to monitor progress, this application empowers users to build and maintain positive daily routines. Overall, this project has been a valuable exercise in enhancing the developer's technical skills and understanding of practical software development principles.

## 8. Future Scope

While the current version of the Habit Tracker provides a solid foundation, several enhancements could be implemented in the future to further improve its functionality and user experience:

* **Graphical User Interface (GUI):** Developing a GUI using libraries like Swing or JavaFX would significantly enhance the application's usability and visual appeal.
* **Daily Reminders/Notifications:** Implementing a system for sending daily reminders or notifications could help users stay on track with their habits.
* **Cloud Data Synchronization:** Integrating cloud storage capabilities would allow users to access and manage their habits across multiple devices.
* **Habit Categories and Filtering:** Adding the ability to categorize habits and filter them based on different criteria would improve organization and analysis.
* **Long-Term Statistics and Trends:** Tracking and displaying long-term statistics and trends related to habit completion would provide users with deeper insights into their progress.