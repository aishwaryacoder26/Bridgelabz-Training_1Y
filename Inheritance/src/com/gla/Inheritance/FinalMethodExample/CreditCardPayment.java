package com.gla.Inheritance.FinalMethodExample;

public class CreditCardPayment extends Payment {

    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        // Subclass can change payment processing
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}