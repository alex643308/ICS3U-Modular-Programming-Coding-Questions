//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void showMenu() {
        System.out.println("1.deposit");
        System.out.println("2.withdrawl");
        System.out.println("3.check balance");
        System.out.println("4.exit");
    }
    public static double deposit(double balance, double amount) {
        return balance + amount;
    }
    public static double withdrawl(double balance, double amount) {
        return balance - amount;
    }
    public static double checkBalance(double balance) {
        return balance;
    }
    public static double getValidAmount(Scanner scanner) {
        double ValidAmount;
        do {
            ValidAmount = scanner.nextDouble();
        } while (ValidAmount <= 0);
        return ValidAmount;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         double balance = 100;
         int choice;
         do {
             showMenu();
             System.out.println("Enter choice:");
             choice = scanner.nextInt();

             if (choice == 1) {
                 // Deposit money
                 System.out.print("Enter amount to deposit: ");
                 double amount = getValidAmount(scanner);
                 balance = deposit(balance, amount);
             }
             else if (choice == 2) {
                 // Withdraw money
                 System.out.print("Enter amount to withdraw: ");
                 double amount = getValidAmount(scanner);
                 balance = withdrawl(balance, amount);
             }
             else if (choice == 3) {
                 // Display current balance
                 System.out.println("Current Balance: $" + checkBalance(balance));
             }

         } while (choice != 4);
    }
         }

