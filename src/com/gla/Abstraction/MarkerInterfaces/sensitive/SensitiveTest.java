package com.gla.Interface.MarkerInterfaces.sensitive;

public class SensitiveTest {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        Product product = new Product();

        DataProcessor.process(acc);
        DataProcessor.process(product);
    }
}