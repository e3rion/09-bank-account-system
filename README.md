# Bank Account System

A simple console bank with several accounts.

## Features

- Create accounts, deposit, withdraw, check the balance, and transfer between accounts
- Deposits must be positive, and withdrawals can't exceed the balance
- Accounts are stored in an array and found by account number
- Amounts shown with 2 decimals

## What I learned

- Writing my first real class (`BankAccount`): fields, a constructor and getters
- `private` vs `public`, and encapsulation
- `this`, and objects vs `static` methods

## How to run

Open this folder in IntelliJ IDEA (**File > Open**) and run `BankApp.java` in `src`.

Or from a terminal in this folder:

```bash
javac -d out src/*.java
java -cp out BankApp
```
