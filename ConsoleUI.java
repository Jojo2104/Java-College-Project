public class ConsoleUI {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    public static void printTitle(String title) {
        System.out.println(BLUE + BOLD + "==============================");
        System.out.println("        " + title);
        System.out.println("==============================" + RESET);
    }

    public static void printColored(String message, String color) {
        System.out.println(color + message + RESET);
    }

    public static void printError(String message) {
        printColored("Error: " + message, RED);
    }

    public static void printSuccess(String message) {
        printColored(message, GREEN);
    }

   
    public static void printHabitCard(Habit habit, int index) {
    String name = habit.getName();
    int completed = habit.getCompletedCount();
    int goal = habit.getGoalCount();
    int percent = habit.getCompletionPercentage();
    String dailyStatus = habit.isCompleted() ? "Yes" : "No"; // <--- Add this line

    String progressBar = getColoredProgressBar(habit);
    String color = getColorForPercentage(percent);

    String top = "+------------------------------+";
    String title = String.format("| %2d. %-26s|", index + 1, name);
    String statLine = String.format("| Completed: %-4d / %-4d        |", completed, goal);
    String dailyLine = String.format("| Completed Today: %-9s     |", dailyStatus); // <--- Add this line
    String bottom = "+------------------------------+";

    System.out.println(top);
    System.out.println(title);
    System.out.println("| Progress:                    |");
    System.out.println("| " + color + progressBar + RESET + " |");
    System.out.println(statLine);
    System.out.println(dailyLine); // <--- Add this line
    System.out.println(bottom);
    System.out.println();
}


       


    private static String getColorForPercentage(int percent) {
        if (percent >= 75) return GREEN;
        if (percent >= 40) return CYAN;
        if (percent >= 20) return YELLOW;
        return RED;
    }

    
    public static String getColoredProgressBar(Habit habit) {
        int percent = habit.getCompletionPercentage();
        int bars = percent / 10;
        StringBuilder bar = new StringBuilder("[");

        for (int i = 0; i < 10; i++) {
            if (i < bars) {
                bar.append("#");
            } else {
                bar.append("-");
            }
        }

        bar.append("] ").append(percent).append("%");
        return bar.toString();
    }
   
    
}
