package com.gla.Inheritance.devices;

public abstract class Device {
    protected String name;

    public Device(String name) {
        this.name = name;
    }
    public abstract void start();
    public void info() {
        System.out.println("Device name: " + name);
    }
}