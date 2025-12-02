import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n--- BANKING SYSTEM ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter username: ");
                String user = sc.nextLine();
                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                if (bank.registerUser(user, pass))
                    System.out.println("Registration successful!");
                else
                    System.out.println("User already exists!");

            } else if (choice == 2) {
                System.out.print("Enter username: ");
                String user = sc.nextLine();
                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                User loggedUser = bank.login(user, pass);

                if (loggedUser == null) {
                    System.out.println("Invalid login!");
                    continue;
                }

                System.out.println("\nWelcome, " + loggedUser.getUsername());

                while (true) {
                    System.out.println("\n--- Account Menu ---");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. View Transaction History");
                    System.out.println("5. Logout");
                    System.out.print("Enter choice: ");

                    int op = sc.nextInt();

                    if (op == 1) {
                        System.out.println("Balance: ₹" + loggedUser.getAccount().getBalance());

                    } else if (op == 2) {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        loggedUser.getAccount().deposit(amt);
                        System.out.println("Deposited ₹" + amt);

                    } else if (op == 3) {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();

                        if (loggedUser.getAccount().withdraw(amt))
                            System.out.println("Withdrawn ₹" + amt);
                        else
                            System.out.println("Insufficient balance!");

                    } else if (op == 4) {
                        for (String t : loggedUser.getAccount().getTransactions())
                            System.out.println(t);

                    } else if (op == 5) {
                        break;
                    }
                }

            } else if (choice == 3) {
                break;
            }
        }

        sc.close();
    }
}

