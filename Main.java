import java.util.Scanner;

public class Main {
    static Scanner s = new Scanner(System.in);
    static int choice;
    static String accountName;
    static int balance;
    static int toAdd;
    static int toWithdraw;

    static void start() {

        System.out.println("Choose the action to be performed: ");
        String[] actions = { "Create Account", "Add Balance", "Withdraw Balance", "Get Statement" };
        for (int i = 1; i <= 4; i++) {
            System.out.println(i + " " + actions[i - 1]);
        }

        getChoice();

        while (choice > 4 || choice < 1) {
            System.out.println("Please choose from the options!");
            getChoice();
        }
        performAction(choice);
    }

    static void getChoice() {
        System.out.print("Enter your choice: ");
        while (true) {
            if (s.hasNextInt()) {
                choice = s.nextInt();
                break;
            } else {
                System.out.println("Please enter a number!");
                System.out.print("Enter your choice: ");
                s.next();

            }
        }
    }

    static void performAction(int c) {
        switch (c) {
            case 1:
                createAccount();
                break;
            case 2:
                addBalance();
                break;
            case 3:
                withDrawBalance();
                break;
            case 4:
                getStatement();
                break;
            default:
                break;
        }
    }

    static void createAccount() {
        System.out.println("Welcome To The Account Creation Page!");
        System.out.print("Enter Name: ");
        while (true) {
            s.nextLine();
            accountName = s.nextLine();
            if (!accountName.trim().isEmpty()) {
                break;
            } else {
                System.out.println("Please enter a valid name!");
                System.out.print("Enter your name: ");
            }

        }
        balance = 0;
        System.out.println("Account with name: " + accountName + " Created Successfully!");
        start();
    }

    static void addBalance() {
        if (accountName == null || accountName.trim().isEmpty()) {
            System.out.println("Please Create an Account First!");
            createAccount();
            return;
        }
        System.out.print("Enter the amount to be added: ");
        while (true) {
            if (s.hasNextInt()) {
                toAdd = s.nextInt();
                break;
            } else {
                System.out.println("Please enter a valid number!");
                System.out.print("Enter amount to be added: ");
                s.next();
            }
        }
        System.out.println("Adding " + toAdd + " ...");
        if(toAdd<1){
            System.out.println("Please Enter positive value!");
            addBalance();
            return;
        }
        balance += toAdd;
        toAdd = 0;
        System.out.println("Added Successfully!");
        System.out.println("Your new balance is: " + balance);
        start();
    }

    static void withDrawBalance() {
        if (accountName == null || accountName.trim().isEmpty()) {
            System.out.println("Please Create an Account First!");
            createAccount();
            return;
        }
        System.out.print("Enter the amount to be withdrawn: ");
        while (true) {
            if (s.hasNextInt()) {
                toWithdraw = s.nextInt();
                break;
            } else {
                System.out.println("Please enter a valid number!");
                System.out.print("Enter amount to be withdrawn: ");
                s.next();
            }
        }
        System.out.println("Withdrawing " + toWithdraw + " ...");
        if(toWithdraw>balance){
            System.out.println("You only have " + balance + " !");
            withDrawBalance();
            return;
        }

        balance -= toWithdraw;
        toWithdraw = 0;
        System.out.println(toWithdraw + " Withdrawn Successfully!");
        System.out.println("Your new balance is: " + balance);
        start();
    }

    static void getStatement() {
        if (accountName == null || accountName.trim().isEmpty()) {
            System.out.println("Please Create an Account First!");
            createAccount();
            return;
        }
        System.out.println("Account Name: " + accountName);
        System.out.println("Account Balance: " + balance);
        start();
    }

    public static void main(String[] args) {
        System.out.println("Welcome To the Banking App!");
        start();
    }

}
