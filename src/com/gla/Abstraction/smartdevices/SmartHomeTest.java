package com.gla.Interface.smartdevices;

public class SmartHomeTest {
    public static void main(String[] args) {
        SmartDevice[] devices = {new Light(), new AC(), new TV()};

        System.out.println("Turning all devices ON:");
        for (SmartDevice d : devices) d.turnOn();

        System.out.println("\nTurning all devices OFF:");
        for (SmartDevice d : devices) d.turnOff();
    }
}