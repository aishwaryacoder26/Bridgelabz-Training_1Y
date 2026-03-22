package com.gla.Inheritance.InterfaceExample;

public class TestVehicle {
    public static void main(String[] args) {
        Drivable car = new Car();
        car.drive();

        FlyingCar fc = new FlyingCar();
        fc.drive();
        fc.fly();
    }
}