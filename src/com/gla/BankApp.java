package com.gla;

import java.util.ArrayList;

public class BankApp {

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(101, "Rahul", 8000));
        accounts.add(new CurrentAccount(102, "Aman", 15000));

        for (BankAccount acc : accounts) {
            System.out.println("---------------");
            acc.displayDetails();

            acc.deposit(2000);
            acc.withdraw(1000);
            double interest = acc.calculateInterest();
            System.out.println("Interest: " + interest);

            if (acc instanceof Loanable) {
                Loanable loanAcc = (Loanable) acc;

                loanAcc.applyForLoan(50000);

                if (loanAcc.calculateLoanEligibility()) {
                    System.out.println("Loan Approved");
                } else {
                    System.out.println("Loan Rejected");
                }
            }
        }
    }
}