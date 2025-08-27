import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;


public class HabitTracker {
    private final List<Habit> habits;

    public HabitTracker() {
        habits = new ArrayList<>();
    }

    public void addHabit(String name) {
        habits.add(new Habit(name));
    }

    public void removeHabit(int index) {
        if (index >= 0 && index < habits.size()) {
            habits.remove(index);
        }
    }

    public void toggleHabitCompletion(int index) {
        if (index >= 0 && index < habits.size()) {
            habits.get(index).toggleCompleted();
        }
    }

    public void setHabitGoal(int index, int goal) {
        if (index >= 0 && index < habits.size()) {
            habits.get(index).setGoal(goal);
        }
    }

    public void resetAllHabits() {
        for (Habit habit : habits) {
            habit.resetDailyStatus();
        }
    }


    public void editHabitName(int index, String newName) {
        if (index >= 0 && index < habits.size()) {
            habits.get(index).editHabit(newName);
        }
    }

    public List<Habit> getHabits() {
        return habits;
    }

   public void printHabits() {
    if (habits.isEmpty()) {
        ConsoleUI.printError("Error: No habits to show.");
    } else {
        ConsoleUI.printTitle("Your Habits");
        for (int i = 0; i < habits.size(); i++) {
            ConsoleUI.printHabitCard(habits.get(i), i);
        }
    }
   }
   private static final String SAVE_FILE = "Habits.txt";

public void saveHabitsToFile() {
    try (PrintWriter writer = new PrintWriter(new FileWriter(SAVE_FILE))) {
        for (Habit habit : habits) {
            writer.println(habit.toDataString());
        }
        ConsoleUI.printSuccess("Habits saved successfully.");
    } catch (IOException e) {
        ConsoleUI.printError("Error: Failed to save habits: " + e.getMessage());
    }
}

public void loadHabitsFromFile() {
    habits.clear();
    File file = new File(SAVE_FILE);
    if (!file.exists()) return;

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = reader.readLine()) != null) {
            habits.add(Habit.fromDataString(line));
        }
        ConsoleUI.printSuccess("Habits loaded successfully.");
    } catch (IOException e) {
        ConsoleUI.printError("Failed to load habits: " + e.getMessage());
    }
}

}
