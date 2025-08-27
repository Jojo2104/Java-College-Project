import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HabitTracker tracker = new HabitTracker();
        tracker.loadHabitsFromFile();
        int choice;

        do {
           ConsoleUI.printTitle("Habit Tracker");

            System.out.println("1. Add Habit");
            System.out.println("2. Set Goal for Habit");
            System.out.println("3. Mark Habit Completed");
            System.out.println("4. Reset Daily Status");

            System.out.println("5. Edit Habit");
            System.out.println("6. Remove Habit");
            System.out.println("7. View All Habits");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.next(); // clear invalid input
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter habit name: ");
                    String name = scanner.nextLine();
                    tracker.addHabit(name);
                    break;

                case 6:
                    tracker.printHabits();
                    System.out.print("Enter habit number to remove: ");
                    int removeIndex = scanner.nextInt() - 1;
                    tracker.removeHabit(removeIndex);
                    break;

                case 3:
                    tracker.printHabits();
                    System.out.print("Enter habit number to mark as completed: ");
                    int toggleIndex = scanner.nextInt() - 1;
                    tracker.toggleHabitCompletion(toggleIndex);
                    break;

                case 4:
                    tracker.resetAllHabits();
                    System.out.println("All habits have been reset for the day.");
                    break;

                case 5:
                    tracker.printHabits();
                    System.out.print("Enter habit number to edit: ");
                    int editIndex = scanner.nextInt() - 1;
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter new name for the habit: ");
                    String newName = scanner.nextLine();
                    tracker.editHabitName(editIndex, newName);
                    break;

                case 2:
                    tracker.printHabits();
                    System.out.print("Enter habit number to set goal: ");
                    int goalIndex = scanner.nextInt() - 1;
                    System.out.print("Enter goal count: ");
                    int goal = scanner.nextInt();
                    tracker.setHabitGoal(goalIndex, goal);
                    break;

                case 7:
                    tracker.printHabits();
                    break;

                case 8:
                    System.out.println("Saving and exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);
tracker.saveHabitsToFile();

        scanner.close();
    }
}