import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double balance = 0.00;
        double withdraw;
        double deposit;
        String Exit;
        int choice = 0;
        boolean itWorks = true;

        System.out.println("Welcome to our ATM.");
        System.out.println("----------------------");
        while (itWorks) {

            System.out.println(" ");
            System.out.println("ATM Menu");
            System.out.println("1. Show balance");
            System.out.println("2. Withdrawal");
            System.out.println("3. Deposit");
            System.out.println("4. Done");
            System.out.print("Choose your Service (1-4): ");

            choice = scanner.nextInt();

            System.out.println("---------------------- ");


            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance -= withdraw(balance);
                case 3 -> balance += deposit(balance);
                case 4 -> itWorks = false;
                default -> System.out.println("Invalid Option");

            }
            ;
            System.out.println("----------------------");


        }
        System.out.println("Thank you for using our ATM.");
        System.out.println("Take your card!");

    }
//*********Balance***********************

    static void showBalance(double balance) {
        System.out.println("Balance: " + balance);
    }

    //*********Deposits***********************
    static double deposit(double withdraw) {
        double amount;
        System.out.print("Enter amount you want to deposit: ");
        amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Cannot deposit a negative amount");
            return 0;
        } else if (amount == 0) {
            System.out.println("Cannot deposit a amount of 0");
            return 0;
        } else {
            System.out.println("A deposit of " + amount + " was successful.");
            return amount;
        }

    }

    //*********Withdrwal***********************

    static double withdraw(double balance) {
        double amount;
        System.out.print("Enter the amount you want to Withdraw: ");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.print("Cannot withdraw a negative amount.");
            return 0;
        } else if (amount == 0) {
            System.out.print("You cannot withdraw an amount of 0");
            return 0;
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
            return 0;
        } else {
            System.out.println("The withdrwal for an amount of " + amount + " Was successful.");
            return amount;
        }
     }
}