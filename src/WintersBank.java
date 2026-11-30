import java.io.*;
import java.util.*;

public class WintersBank {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        double deposit;
        double withdraw;
        double percent;
        System.out.print("Enter Account Number: ");
        int accountNumber = scanner.nextInt();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        Account user = new Account(accountNumber, password);
        System.out.println("what would you like to do?");
        System.out.println( "1 View check balance\n" +
                            "2 View savings balance\n" +
                            "3 Withdraw funds from checkings\n" +
                            "4 Deposit funds from checkings\n" +
                            "5 Divide funds between checkings and saving\n" +
                            "6 Withdraw funds from savings\n" +
                            "7 Deposit funds to savings");

        switch(choice){
            case 1:
                System.out.println("Your balance is $" + user.getCheckings());
            case 2:
                System.out.println("Your balance is $" + user.getSavings());
            case 3:
                System.out.println("How much would you like to withdraw?");
                user.addSavings(scanner.nextDouble());
            case 4:
                System.out.println("How much would you like to deposit?");
                user.addChecking(scanner.nextDouble());
            case 5:
                System.out.println("How much money are you depositing: ");
                deposit = scanner.nextInt();

                System.out.println("What percent should go into your checking(1-100): ");
                percent = scanner.nextInt()/100;

                user.divide(deposit, percent);
            case 6:
                System.out.println("How much would you like to withdraw: ");
                user.subtractSavings(scanner.nextDouble());
            case 7:
                System.out.println("How much would you like to deposit: ");
                user.subtractSavings(scanner.nextDouble());
            default:
                System.out.println("Invalid option");
        }
    }

    public static void history(){
        try{
            Scanner scan = new Scanner(new File("History.txt"));
        }catch (FileNotFoundException fnfe){
            System.out.println("No file.");
        }
    }
    public String Security(String username, String password) throws IllegalArgumentException {
        if (password.length() < 10) {
            throw new IllegalArgumentException("Password not long enough.");
        }
        return " ";

    }


}
