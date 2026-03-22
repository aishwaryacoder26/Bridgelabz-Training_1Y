package com.gla.Inheritance.hierarchical;

public class BankDemo {

    public static void main(String[] args) {

        BankAccount a1 = new SavingsAccount(101, 50000, 5.5);
        BankAccount a2 = new CheckingAccount(102, 30000, 10000);
        BankAccount a3 = new FixedDepositAccount(103, 100000, 12);

        System.out.println("\n--- Savings Account ---");
        ((SavingsAccount) a1).displayAccountType();
        a1.displayDetails();

        System.out.println("\n--- Checking Account ---");
        ((CheckingAccount) a2).displayAccountType();
        a2.displayDetails();

        System.out.println("\n--- Fixed Deposit Account ---");
        ((FixedDepositAccount) a3).displayAccountType();
        a3.displayDetails();
    }
}