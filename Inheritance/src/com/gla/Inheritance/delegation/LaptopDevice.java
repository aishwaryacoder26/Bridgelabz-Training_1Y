package com.gla.Inheritance.delegation;

public class LaptopDevice extends Gadget {
    private int ram;

    public LaptopDevice(String name, int ram) {
        super(name);
        this.ram = ram;
    }

    @Override
    public void start() {
        System.out.println(name + " is booting with RAM: " + ram + "GB");
    }
}