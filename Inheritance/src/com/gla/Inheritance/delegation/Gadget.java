package com.gla.Inheritance.delegation;

public class Gadget {
    protected String name;

    public Gadget(String name) {
        this.name = name;
    }

    public void info() {
        System.out.println("Gadget: " + name);
    }

    public void start() {
        System.out.println(name + " is starting...");
    }
}