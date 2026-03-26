package com.gla.Interface.digitalpayment;

public class PaymentTest {
    public static void main(String[] args) {
        PaymentMethod[] methods = {new UPI(), new CreditCard(), new Wallet()};
        double amount = 500;

        System.out.println("Making payments:");
        for (PaymentMethod m : methods) m.pay(amount);
    }
}