package com.gla.ExceptionHandling.bank;

public class TestBank {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        try {
            double amount = 1500;
            account.withdraw(amount);
        }

        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println("Invalid amount!");
        }

        finally {
            System.out.println("Transaction completed");
        }
    }
}