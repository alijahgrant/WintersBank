import java.io.*;
import java.util.*;
public class WintersBank {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        accountCheck();
        System.out.println("Thank you for using WintersBank. Have a good day.");
    }
    public static void accountCheck() {
        while (true) {
            System.out.print("Do you have an account? (yes/no/exit): ");
            String response = scanner.nextLine().trim().toLowerCase();

            switch (response) {
                case "yes":
                    try {
                        Account existingUser = login();
                        menu(existingUser);
                        return; // Exit loop after user finishes menu
                    } catch (IllegalArgumentException e) {
                        System.out.println("Login failed: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input: Account number must be digits.");
                        scanner.nextLine(); // Clear bad input
                    }
                    break;
                case "no":
                    Account newUser = createAccount();
                    menu(newUser);
                    return;
                case "exit":
                    return;
                default:
                    System.out.println("Invalid response. Please enter 'yes', 'no', or 'exit'.");
                    break;
            }
        }
    }

    public static Account createAccount() {
        System.out.println("What is your first name?");
        String first = scanner.nextLine().trim();

        System.out.println("What is your last name?");
        String last = scanner.nextLine().trim();

        System.out.println("What would you like your password to be? (length must be between 5-10 characters)");
        String password = scanner.nextLine();

        while (password.length() < 5 || password.length() > 10) {
            System.out.println("Invalid length. Password must be between 5-10 characters. Try again:");
            password = scanner.nextLine();
        }

        return new Account(first + " " + last, password);
    }

    public static Account login() {
        System.out.print("Enter Account Number: ");
        int accountNumber = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        return new Account(accountNumber, password);
    }

    public static void menu(Account user) {
        int choice = 0;

        while (choice != -1) {
            System.out.println("\nWelcome, " + user.getAccountHolder() + "! What would you like to do?");
            System.out.println("""
                    1 View checking balance
                    2 View savings balance
                    3 Withdraw funds from checking
                    4 Deposit funds to checking
                    5 Divide funds between checking and savings
                    6 Withdraw funds from savings
                    7 Deposit funds to savings
                    -1 Exit""");

            try {
                choice = scanner.nextInt();

                switch (choice) {
                    case -1:
                        break;
                    case 1:
                        System.out.printf("Your checking balance is $%.2f%n", user.getCheckings());
                        break;
                    case 2:
                        System.out.printf("Your savings balance is $%.2f%n", user.getSavings());
                        break;
                    case 3:
                        System.out.println("How much would you like to withdraw?");
                        user.withdrawChecking(scanner.nextDouble());
                        System.out.printf("Withdrawal successful. New checking balance: $%.2f%n", user.getCheckings());
                        break;
                    case 4:
                        System.out.println("How much would you like to deposit?");
                        user.depositChecking(scanner.nextDouble());
                        System.out.printf("Deposit successful. New checking balance: $%.2f%n", user.getCheckings());
                        break;
                    case 5:
                        System.out.println("How much money are you depositing: ");
                        double deposit = scanner.nextDouble();

                        System.out.println("What percent should go into your checking (1.0-99.0): ");
                        double percent = scanner.nextDouble() / 100.0;

                        // Print the status message returned by divide()
                        System.out.println(user.divide(deposit, percent));
                        break;
                    case 6:
                        System.out.println("How much would you like to withdraw: ");
                        user.withdrawSavings(scanner.nextDouble());
                        System.out.printf("Withdrawal successful. New savings balance: $%.2f%n", user.getSavings());
                        break;
                    case 7:
                        System.out.println("How much would you like to deposit: ");
                        user.depositSavings(scanner.nextDouble());
                        System.out.printf("Deposit successful. New savings balance: $%.2f%n", user.getSavings());
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                // Catches overdrafts or negative deposit errors thrown by Account
                System.out.println("Transaction failed: " + e.getMessage());
            } catch (InputMismatchException e) {
                // Catches non-numeric input so the scanner doesn't enter an infinite loop
                System.out.println("Invalid input: Please enter a valid number.");
                scanner.nextLine(); // Clear invalid token from buffer
            }
        }
    }
}
