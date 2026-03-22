package com.gla.Inheritance.theory;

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