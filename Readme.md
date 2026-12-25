# Console Banking App

A menu-driven banking application written in core Java. It runs in the terminal, manages multiple accounts, and saves them to a file so data 
no no al  la la.

Hello feature testing no testing just checking something.

## Features

- Create an account with an account number, holder name and opening balance
- Deposit and withdraw money
- Check an account balance
- Save accounts to `accounts.txt` on exit and reload them on the next start
- Input validation: rejects non-numeric input, negative amounts, duplicate account numbers and names with digits
- Custom `InsufficientBalanceException` for withdrawals above the balance
- Corrupted or invalid lines in `accounts.txt` are skipped with a message instead of crashing the app

## Concepts used

- OOP: classes, encapsulation (private fields with getters), `toString`
- Collections: `ArrayList` of `Account` objects
- Exception handling: custom checked exception, `try`/`catch`, `IllegalArgumentException`, try-with-resources
- File I/O: `FileWriter`, `BufferedReader`
- Console input with `Scanner`

## Project structure

```
src/BankingApp/
  Main.java                        menu loop
  Bank.java                        account list, input handling, save and load
  Account.java                     account data, deposit and withdraw rules
  InsufficientBalanceException.java
```

## How to run

Requires Java 8 or higher.

```bash
cd src
javac BankingApp/*.java
java BankingApp.Main
```

`accounts.txt` is created in the folder you run the program from.

## Sample run

```
1. Create Account
2. Deposit
3. Withdraw
4. Check Balance
5. Exit
Enter your choice: 1
Enter Account Number: 101
Enter Holder Name: ratnesh
Enter Initial Balance: 1000
Account is created

Enter your choice: 3
Enter Account Number: 101
Enter Amount: 5000
Insufficient Balance
```

## Data file format

One account per line: `accountNumber,holderName,balance`

```
101,ratnesh,1000.0
```

## Possible improvements

- Use `BigDecimal` for money instead of `double`
- Save after every change, not only on exit
- Add unit tests for `Account` and `Bank`
- Add transfer between accounts and a transaction history

Future Work