package com.gla.Inheritance.devices;

public class Laptop extends Device {
    private int ram;

    public Laptop(String name, int ram) {
        super(name);
        this.ram = ram;
    }

    @Override
    public void start() {
        System.out.println(name + " is booting with RAM: " + ram + "GB");
    }
}