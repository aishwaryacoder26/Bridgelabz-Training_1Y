package com.gla.Interface.digitalpayment;

public class UPI implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via UPI");
    }
}