package com.gla.Inheritance.MinimalOverrideExample;

public class Car extends Vehicle {

    @Override
    public void start() {
        System.out.println("Car engine started.");
    }
}