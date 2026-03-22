package com.gla.Inheritance.LSPExample;

public class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void pay() {
        System.out.println("Processing payment of ₹" + amount);
    }
}