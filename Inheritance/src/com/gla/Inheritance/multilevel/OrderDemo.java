package com.gla.Inheritance.multilevel;

public class OrderDemo {

    public static void main(String[] args) {

        Order o1 = new Order(101, "20-03-2026");
        Order o2 = new ShippedOrder(102, "19-03-2026", "TRK123");
        Order o3 = new DeliveredOrder(103, "18-03-2026", "TRK456", "21-03-2026");

        System.out.println("Order 1 Status: " + o1.getOrderStatus());
        System.out.println("Order 2 Status: " + o2.getOrderStatus());
        System.out.println("Order 3 Status: " + o3.getOrderStatus());
    }
}