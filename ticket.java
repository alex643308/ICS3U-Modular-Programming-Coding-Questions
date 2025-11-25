//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static int getAge(Scanner scanner) {
        System.out.println("input ur age:");
        return scanner.nextInt();
    }

    public static String getShowTime(Scanner scanner) {
        System.out.println("enter showtime:");
        return scanner.next();
    }

    public static double calculatePrice(int age, String getShowTime) {
        double price = 0;
        if (age < 18) {
            price = 10;
        } else if (age > 18) {
            price = 20;
        }
        return price;
    }

    public static void printReceipt(double price) {
        System.out.printf("Final Cost: " + price);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            int age = getAge(scanner);
            String showTime = getShowTime(scanner);
            double price = calculatePrice(age, showTime);

            printReceipt(price);
        }
    }
