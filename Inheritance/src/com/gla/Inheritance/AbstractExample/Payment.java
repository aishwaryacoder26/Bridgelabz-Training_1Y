package com.gla.Inheritance.AbstractExample;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }
    public abstract void pay();

    public void validate() {
        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        System.out.println("Payment of ₹" + amount + " is valid.");
    }
}