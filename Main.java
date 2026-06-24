
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //Owen's Bank

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("...................");
            System.out.println("OWEN'S BANK");
            System.out.println("...................");
            System.out.println("1. |Show Balance|");
            System.out.println("2. |Deposit|");
            System.out.println("3. |Withdraw|");
            System.out.println("4. |Exit|");
            System.out.println("...................");

            System.out.println("Select Action (1-4)");
            (choice) = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");


            }
        }
        System.out.println("Thank You for Choosing Owen's Bank");

        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.printf("$%.2f\n", balance);
    }

    static double deposit() {

        double amount;

        System.out.println("Deposit $:");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid: <0");
            return 0;
        } else {
            return amount;

        }
    }

    static double withdraw(double balance) {

        double amount;

        System.out.print("Enter Amount To Be Withdrawn:");
        amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        } else if (amount < 0) {
            System.out.println("Invalid: <0");
            return 0;
        }
        return amount;
    }
}