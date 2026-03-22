package com.gla.Inheritance.AbstractExample;

public class UPIPayment extends Payment {

    public UPIPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}