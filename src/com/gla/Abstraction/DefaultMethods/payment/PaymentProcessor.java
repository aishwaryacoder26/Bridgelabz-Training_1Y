package com.gla.Interface.DefaultMethods.payment;

public interface PaymentProcessor {
    void pay(double amount);
    default void refund(double amount) {
        System.out.println("Refunded " + amount + " using default refund method");
    }
}