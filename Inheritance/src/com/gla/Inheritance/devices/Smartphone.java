package com.gla.Inheritance.devices;

public class Smartphone extends Device {
    private String os;

    public Smartphone(String name, String os) {
        super(name);
        this.os = os;
    }

    @Override
    public void start() {
        System.out.println(name + " is starting with OS: " + os);
    }
}