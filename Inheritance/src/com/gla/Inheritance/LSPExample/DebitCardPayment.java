package com.gla.Inheritance.LSPExample;

public class DebitCardPayment extends Payment {

    public DebitCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid ₹" + amount + " using Debit Card.");
    }
}