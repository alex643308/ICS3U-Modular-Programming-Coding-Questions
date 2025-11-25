//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int steps = 0;
        int option;

        do {
            System.out.println("1. Add Steps");
            System.out.println("2. Show Summary");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            option = input.nextInt();

            if (option == 1) {
                int add = getPositiveInt(input);
                steps = addSteps(steps, add);
                System.out.println("Steps added.");
            }
            else if (option == 2) {

                double calories = calculateCaloriesBurned(steps);
                displaySummary(steps, calories);
            }

        } while (option != 3);
    }


    public static int addSteps(int currentSteps, int stepsToAdd) {
        return currentSteps + stepsToAdd;
    }

    public static double calculateCaloriesBurned(int steps) {
        return steps * 0.04;
    }

    public static void displaySummary(int steps, double calories) {
        System.out.println("--- FITNESS SUMMARY ---");
        System.out.println("Total Steps: " + steps);
        System.out.printf("Calories Burned: %.2f", calories);
    }

    public static int getPositiveInt(Scanner input) {
        int num;
        do {
            System.out.print("Enter a positive number: ");
            num = input.nextInt();
        } while (num <= 0);

        return num;
    }
}
