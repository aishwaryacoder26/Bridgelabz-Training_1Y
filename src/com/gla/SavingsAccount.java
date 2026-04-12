package com.gla;

public class SavingsAccount extends BankAccount implements Loanable {

    private double interestRate = 0.04; // 4%
    private double loanAmount;

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void applyForLoan(double amount) {
        this.loanAmount = amount;
        System.out.println("Loan applied: " + amount);
    }

    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 5000;
    }
}