package com.gla.Inheritance.PolymorphismExample;

public class TestPolymorphism {
    public static void main(String[] args) {

        Equipment e1 = new Ball("Football", 5);
        Equipment e2 = new Racket("Tennis Racket", "Firm");

        System.out.println("=== Principle 14: Polymorphism Demo ===");

        e1.use();
        e2.use();
    }
}