package com.gla.Inheritance.PolymorphismExample;

public class TestPrinciples {
    public static void main(String[] args) {
        System.out.println("=== Principles 14, 15, 16 Demo ===");
        Equipment e1 = new Ball("Football", 5);
        Equipment e2 = new Racket("Tennis Racket", "Firm");

        e1.use();
        e2.use();
        Ball ball = (Ball) e1;
        Racket racket = (Racket) e2;

        System.out.println("Ball bounce height: " + ball.getBounceHeight());
        System.out.println("Racket grip type: " + racket.getGripType());
        ball.setBounceHeight(10);
        racket.setGripType("Soft");
        e1.use();
        e2.use();
    }
}