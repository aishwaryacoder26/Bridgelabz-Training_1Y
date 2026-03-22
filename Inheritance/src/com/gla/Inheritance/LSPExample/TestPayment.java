package com.gla.Inheritance.LSPExample;

public class TestPayment {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment(500);
        Payment p2 = new DebitCardPayment(300);
        Payment p3 = new UPIPayment(200);
        Payment p4 = new WalletPayment(150);

        p1.pay();
        p2.pay();
        p3.pay();
        p4.pay();
    }
}