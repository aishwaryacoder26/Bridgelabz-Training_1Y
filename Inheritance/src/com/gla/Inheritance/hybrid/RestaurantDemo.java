package com.gla.Inheritance.hybrid;

public class RestaurantDemo {

    public static void main(String[] args) {

        Chef c = new Chef("Ramesh", 1, "Italian");
        Waiter w = new Waiter("Suresh", 2, 5);

        System.out.println("\n--- Chef ---");
        c.displayDetails();
        c.performDuties();

        System.out.println("\n--- Waiter ---");
        w.displayDetails();
        w.performDuties();
    }
}