package com.gla.Inheritance.InterfaceExample;

public class FlyingCar implements Drivable, Flyable {

    @Override
    public void drive() {
        System.out.println("Flying car is driving on the road.");
    }

    @Override
    public void fly() {
        System.out.println("Flying car is flying in the sky.");
    }
}