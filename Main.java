package BankingApp;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            Bank bank = new Bank();

            // Load previously saved accounts
            try {
                bank.loadAccounts();
            } catch (IOException e) {
                System.out.println("Error loading accounts: " + e.getMessage());
            }

            while (true) {

                System.out.println("\n===== BANKING SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");

                int choice;

                // Read and validate menu input
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (choice) {

                    case 1:
                        System.out.println(bank.createAccount(sc));
                        break;

                    case 2:
                        bank.deposit(sc);
                        break;

                    case 3:
                        bank.withdraw(sc);
                        break;

                    case 4:
                        bank.checkBalance(sc);
                        break;

                    case 5:
                        try {
                            bank.saveAccount();
                            System.out.println("Accounts are saved.");
                        } catch (IOException e) {
                            System.out.println("Error saving accounts: " + e.getMessage());
                        }

                        return;

                    default:
                        System.out.println("Invalid choice. Please select 1-5.");
                }
            }

        }
    }
}
