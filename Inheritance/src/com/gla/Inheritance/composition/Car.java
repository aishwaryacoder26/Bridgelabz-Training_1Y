package com.gla.Inheritance.composition;

public class Car {

    Engine engine;
    Car() {
        engine = new Engine();
    }

    void startCar() {
        engine.start();
        System.out.println("Car is running");
    }
}