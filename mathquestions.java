//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static int generateRandomNumber(int min, int max) {
        Random rand = new Random();
        return rand.nextInt(max - min + 1) + min;
    }
    public static int askQuestion(int a, int b, Scanner scanner) {
        System.out.println("whats " + a + " + " + b + " ? ");
        return scanner.nextInt();
    }
    public static boolean checkAnswer(int userAnswer, int correctAnswer) {
        return userAnswer == correctAnswer;
    }
    public static void showScore(int correct, int total) {
        System.out.println("Correct: " + correct + " out of " + total);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int correct = 0;
        int total = 5;
        for (int i = 0; i < total; i++) {
            int a = generateRandomNumber(1, 20);
            int b = generateRandomNumber(1, 20);
            int userAnswer = askQuestion(a, b, scanner);
            int correctAnswer = a + b;
            if (checkAnswer(userAnswer, correctAnswer)) {
                System.out.println("correcto!");
                correct++;
            } else {
                System.out.println("Answer is incorrect.");
            }
        }
                showScore(correct, total);




    }
}