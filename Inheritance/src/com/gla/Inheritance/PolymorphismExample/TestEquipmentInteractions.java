package com.gla.Inheritance.PolymorphismExample;

public class TestEquipmentInteractions {
    public static void main(String[] args) {
        Equipment eq1 = new Ball("Tennis Ball", 3);
        Equipment eq2 = new Racket("Badminton Racket", "Firm");
        System.out.println("Testing subclass-superclass interactions:");
        eq1.use();
        eq2.use();
        Ball ball = (Ball) eq1;
        System.out.println("Bounce height of ball: " + ball.getBounceHeight());

        Racket racket = (Racket) eq2;
        System.out.println("Grip type of racket: " + racket.getGripType());
    }
}