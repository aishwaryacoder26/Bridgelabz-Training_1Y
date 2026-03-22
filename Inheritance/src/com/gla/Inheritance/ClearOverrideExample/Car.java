package com.gla.Inheritance.ClearOverrideExample;

public class Car extends Vehicle {

    @Override
    public void start() {
        System.out.println("Car engine started.");
    }
    @Override
    public void stop() {
        System.out.println("Car stopped safely.");
    }

    public void startSportMode() {
        System.out.println("Car started in Sport Mode.");
    }

    public void startEcoMode() {
        System.out.println("Car started in Eco Mode.");
    }
}