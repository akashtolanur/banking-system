# Core Java Bank

A console banking application I’m building while learning Core Java. The project will grow as I learn new Java concepts.

## Current features

- Create a bank account with an owner, ID, and starting balance
- Deposit money into an account
- Withdraw money from an account
- Reject zero or negative amounts
- Prevent withdrawals larger than the account balance
- Display account details and the updated balance
- Catch invalid operation errors and show their messages

## Planned learning features

These are ideas to add as I learn more Java. They are not implemented yet.

- Create and manage multiple accounts
- Find accounts by ID
- Transfer money between accounts
- Keep a transaction history
- Add a console menu for account operations
- Add checking and savings account types
- Save and load account data using files
- Add tests for successful and failed operations

## Java concepts

**Currently practiced:**

- Classes and objects
- Fields, constructors, and methods
- Encapsulation with `private` fields
- `toString()` and `@Override`
- Input validation with exceptions
- `try-catch`

**More concepts to explore:**

- Collections and generics
- Inheritance and polymorphism
- Abstract classes and interfaces
- Enums and records
- File handling
- Unit testing

## Run the application

Open PowerShell in the project folder and run:

```powershell
javac src\Main.java src\Account.java
java -cp src Main
```

## Project structure

```text
bank-app/
├── src/
│   ├── Main.java
│   └── Account.java
└── README.md
```

This is a learning project and will change as new features and Java topics are added.