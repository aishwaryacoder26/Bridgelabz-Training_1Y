package com.gla.Interface.smartdevices;

public class Light implements SmartDevice {
    @Override
    public void turnOn() { System.out.println("Light is ON"); }
    @Override
    public void turnOff() { System.out.println("Light is OFF"); }
}