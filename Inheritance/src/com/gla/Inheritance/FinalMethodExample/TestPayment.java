package com.gla.Inheritance.FinalMethodExample;

public class TestPayment {
    public static void main(String[] args) {
        Payment payment = new CreditCardPayment(500);

        payment.validatePayment();
        payment.pay();
    }
}