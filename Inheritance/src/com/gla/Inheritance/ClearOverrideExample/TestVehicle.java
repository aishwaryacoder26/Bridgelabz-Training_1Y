package com.gla.Inheritance.ClearOverrideExample;

public class TestVehicle {
    public static void main(String[] args) {
        Vehicle v = new Car();

        v.start();
        v.stop();

        Car c = new Car();
        c.startSportMode();
        c.startEcoMode();
    }
}