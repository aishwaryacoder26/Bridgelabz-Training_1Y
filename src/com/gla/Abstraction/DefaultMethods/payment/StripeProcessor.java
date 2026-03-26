package com.gla.Interface.DefaultMethods.payment;

public class StripeProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Stripe");
    }
}