public class Habit {
    private String name;
    private boolean isCompleted;
    private int goalCount;
    private int completedCount;

    public Habit(String name) {
        this.name = name;
        this.isCompleted = false;
        this.goalCount = 0;
        this.completedCount = 0;
    }

    public String getName() {
        return name;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void toggleCompleted() {
        isCompleted = !isCompleted;
        if (isCompleted) {
            completedCount++;
        }
    }

    public void resetDailyStatus() {
        isCompleted = false;
    }

    public void editHabit(String newName) {
        this.name = newName;
    }

    public void setGoal(int goal) {
        this.goalCount = goal;
    }

    public int getGoalCount() {
        return goalCount;
    }

    public int getCompletedCount() {
        return completedCount;
    }

    public int getCompletionPercentage() {
        if (goalCount == 0) return 0;
        return (int) ((completedCount / (double) goalCount) * 100);
    }

public String toDataString() {
    return name + ";" + completedCount + ";" + goalCount;
}

public static Habit fromDataString(String data) {
    String[] parts = data.split(";");
    Habit habit = new Habit(parts[0]);
    habit.completedCount = Integer.parseInt(parts[1]);
    habit.goalCount = Integer.parseInt(parts[2]);
    return habit;
}

}
