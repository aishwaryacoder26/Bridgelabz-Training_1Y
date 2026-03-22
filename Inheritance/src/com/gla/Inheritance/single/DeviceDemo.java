package com.gla.Inheritance.single;

public class DeviceDemo {

    public static void main(String[] args) {

        Thermostat t = new Thermostat("D101", "ON", 24.5);
        t.displayStatus();
    }
}