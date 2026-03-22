package com.gla.Inheritance.InterfaceExample;

public class Car implements Drivable {

    @Override
    public void drive() {
        System.out.println("Car is driving on the road.");
    }
}