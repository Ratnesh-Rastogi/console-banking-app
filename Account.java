package BankingApp;

public class Account {
    private int accountNumber;
    private String holderName;
    private double balance;

    Account(int num, String name, double balance) {
        this.accountNumber = num;
        this.holderName = name;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (balance < amount) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        balance = balance - amount;
    }

    @Override
    public String toString() {
        return ("Account Number: " + getAccountNumber() +
                "\nHolder Name: " + getHolderName() +
                "\nBalance: " + getBalance());
    }

}
