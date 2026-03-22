package com.gla.Inheritance.LSPExample;

public class WalletPayment extends Payment {

    public WalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid ₹" + amount + " using Wallet.");
    }
}