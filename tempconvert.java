//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static double cToF(double c) {
        return (c * 9/5) + 32;
    }

    public static double fToC(double f) {
        return (f - 32) * 5/9;
    }

    public static double cToK(double c) {
        return c + 273.15;
    }

    public static int showMenuAndGetChoice(Scanner input) {
        System.out.println("welcome to this temperture converter");
        System.out.println("1. Celcius to fehrenhit");
        System.out.println("2. feherenhit to celcius");
        System.out.println("3. celcius to kelvin");
        System.out.println("4. exit");
        return input.nextInt();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
                do {
                    choice = showMenuAndGetChoice(scanner);
                    if (choice == 1) {
                        System.out.println("input celcius:");
                        double c = scanner.nextDouble();
                        System.out.println(cToF(c));
                    } else if (choice == 2) {
                        System.out.println("input feherenhit:");
                        double f = scanner.nextDouble();
                        System.out.println(fToC(f));
                    } else if(choice == 3) {
                        System.out.println("input celcius");
                        double c = scanner.nextDouble();
                        System.out.println(cToK(c));
                    } else if(choice == 4) {
                        System.out.println("goodbye");
                    }

                } while(choice != 4);


    }
}