package com.gla.Interface.DefaultMethods.payment;

public class PaymentTest {
    public static void main(String[] args) {
        PaymentProcessor[] processors = {new PayPalProcessor(), new StripeProcessor()};

        for (PaymentProcessor p : processors) {
            p.pay(500);
            p.refund(100);
        }
    }
}