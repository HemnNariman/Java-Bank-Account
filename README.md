BankAccount Java Project
Overview
This is a simple Java project demonstrating object-oriented programming (OOP) concepts such as encapsulation, getters and setters, and basic bank account operations.
The project consists of two classes:
1.	BankAccount – Represents a bank account with fields for account number, balance, name, email, and phone number.
2.	Main – Contains the main method that creates an instance of BankAccount and tests the deposit and withdrawal functionality.
________________________________________
Features
•	Encapsulation: All fields in BankAccount are private and accessed through getters and setters.
•	Deposit method: Adds a positive amount to the account balance and prints the new balance.
•	Withdraw method: Subtracts an amount from the balance only if the account has sufficient funds.
•	Validation: Ensures that negative deposits or withdrawals are not allowed.
•	Account information: Shows account details such as number, name, email, phone, and current balance.
________________________________________
How it works
1.	Create an instance of BankAccount.
2.	Use setters to assign account number, name, email, phone, and initial balance.
3.	Call deposit(amount) to add funds to the account.
4.	Call withdraw(amount) to remove funds if the balance is sufficient.
5.	Print the final balance using the getter.
Example Output:
Account Number: 1234567890
Initial Balance $: 10000.0
Account Name: Dio Brando
Account Email: DioBrando@jojo.com
Account Phone Number: 123-456-7890
Deposited: 1000.0. New balance: 11000.0
Withdrawn: 500.0. New balance: 10500.0
Insufficient funds for withdrawal.
Deposit amount must be positive.
Final Balance $: 10500.0
________________________________________
Purpose
This project is intended for learning OOP in Java, focusing on:
•	Creating classes and objects
•	Using encapsulation for data protection
•	Implementing basic methods with logic for deposits and withdrawals

