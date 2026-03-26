package com.gla.Interface.DefaultMethods.payment;

public class PayPalProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via PayPal");
    }
}