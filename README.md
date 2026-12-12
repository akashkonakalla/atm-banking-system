# ATM Banking System

A Java console application that demonstrates a basic ATM menu and transaction flow.

## Features

- Display the current in-memory account balance.
- Deposit an amount.
- Withdraw an amount when sufficient balance is available.
- Exit through a menu-driven interaction.
- Handle invalid menu selections.

## Technology

- Java
- Scanner for console input
- Switch expressions and loops

## Run Locally

### Prerequisite

Install a JDK that supports the switch-arrow syntax used in the source.

### Compile and run

From the repository root:

```bash
javac -d out src/com/akash/atmbanking/ATMBankingSystem.java
java -cp out com.akash.atmbanking.ATMBankingSystem
```

## Implementation Notes

The balance is stored in a local variable and exists only while the program is running. This is an educational console exercise, not a production banking system: it does not connect to a bank, persist transactions, authenticate users, or process real funds.

## Concepts Practised

- Java control flow
- Loops and switch statements
- Console input with `Scanner`
- Basic arithmetic and conditional validation

## Author

**Akash Konakalla** · [GitHub](https://github.com/akashkonakalla)
