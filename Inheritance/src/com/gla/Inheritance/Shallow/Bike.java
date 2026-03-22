package com.gla.Inheritance.Shallow;

public class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike engine started.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped safely.");
    }
}