package com.gla.Interface.digitalpayment;

public class Wallet implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Wallet");
    }
}