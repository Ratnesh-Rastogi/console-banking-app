package BankingApp;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private ArrayList<Account> account = new ArrayList<>();

    private int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            String input = sc.nextLine();

            try {
                int value = Integer.parseInt(input.trim());

                if (value > 0) {
                    return value;
                }

                System.out.println("Number must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }
    }

    private double readDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            String input = sc.nextLine();

            try {
                double value = Double.parseDouble(input.trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Enter a finite number.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid number.");
            }
        }
    }

    private String readString(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (value.matches("[a-zA-Z ]+")) {
                return value;
            }

            System.out.println("Invalid input! Please enter letters only.");
        }
    }

    String createAccount(Scanner sc) {

        int accNum = readInt(sc, "Enter Account Number: ");
        Account account1 = findAccount(accNum);
        if (account1 != null) {
            return "Account already Exists";
        }


        String name = readString(sc, "Enter Holder Name: ");

        double balance = readDouble(sc, "Enter Initial Balance: ");
        if (balance < 0)
            return "balance cant be negative";

        Account acc = new Account(accNum, name, balance);
        account.add(acc);
        return "Account is created\n";
    }

    Account findAccount(int number) {
        for (Account e : account) {
            if (number == e.getAccountNumber()) {
                return e;
            }
        }
        return null;

    }

    void deposit(Scanner sc) {
        int number = readInt(sc, "Enter Account Number: ");

        double amount = readDouble(sc, "Enter Amount: ");

        Account account1 = findAccount(number);
        if (account1 != null) {
            try {
                account1.deposit(amount);
                System.out.println("Amount is deposited in your account");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Account doesn't exist.");
        }
    }

    void withdraw(Scanner sc) {
        int number = readInt(sc, "Enter Account Number: ");

        double amount = readDouble(sc, "Enter Amount: ");
        Account account1 = findAccount(number);
        if (account1 != null) {
            try {
                account1.withdraw(amount);
                System.out.println("Amount is withdrawn from your account");
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("Account doesn't exist.");
        }
    }

    void checkBalance(Scanner sc) {
        int number = readInt(sc, "Enter Account Number: ");
        Account account1 = findAccount(number);
        if (account1 != null) {
            System.out.println("Your balance is: " + account1.getBalance());
        } else {
            System.out.println("Account doesn't exist.");
        }
    }

    void saveAccount() throws IOException {
        try (FileWriter writer = new FileWriter("accounts.txt")) {
            for (Account ele : account) {
                writer.write(ele.getAccountNumber() + ",");
                writer.write(ele.getHolderName() + ",");
                writer.write(ele.getBalance() + "\n");
            }
        }

    }

    void loadAccounts() throws IOException {
        File file = new File("accounts.txt");
        if (file.exists()) {
            try (BufferedReader read = new BufferedReader(new FileReader("accounts.txt"))) {
                String line = read.readLine();
                while (line != null) {
                    try {
                        if (line.trim().isEmpty()) {
                            line = read.readLine();
                            continue; // Skip empty lines
                        }
                        String[] data = line.split(",");

                        if (data.length != 3) {
                            throw new IllegalArgumentException("Invalid data format in file: " + line);
                        }

                        int accNum = Integer.parseInt(data[0]);
                        String name = data[1];
                        double balance = Double.parseDouble(data[2]);

                        if (accNum <= 0 || name.isEmpty() || balance < 0
                                || !Double.isFinite(balance)) {
                            throw new IllegalArgumentException(
                                    "Invalid account details");
                        }

                        if (findAccount(accNum) == null) {
                            Account acc1 = new Account(accNum, name, balance);
                            account.add(acc1);
                        } else {
                            System.out.println("Duplicate account found in file: " + accNum);
                        }
                    } catch (IllegalArgumentException e) {

                        System.out.println("Skipping bad line: " + line);
                        System.out.println("Reason: " + e.getMessage());
                    }
                    line = read.readLine();
                }
            }
        }
    }
}
