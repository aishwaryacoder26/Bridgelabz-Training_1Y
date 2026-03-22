package com.gla.Inheritance.DocumentedExample;

public class TestPayment {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment(500);
        Payment p2 = new UPIPayment(300);

        p1.validate();
        p1.pay();

        p2.validate();
        p2.pay();
    }
}