package com.gla.Inheritance.MinimalOverrideExample;

public class TestVehicle {
    public static void main(String[] args) {
        Vehicle v = new Car();

        v.start();
        v.stop();
        v.fuelUp();
    }
}