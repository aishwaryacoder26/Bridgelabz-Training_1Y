package com.gla.Inheritance.FinalMethodExample;

public class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public final void validatePayment() {
        if(amount <= 0) {
            throw new IllegalArgumentException("Invalid amount! Must be greater than 0.");
        }
        System.out.println("Payment of ₹" + amount + " is valid.");
    }
    public void pay() {
        System.out.println("Processing payment of ₹" + amount);
    }
}