package com.gla.Inheritance.devices;

public class TestDevices {
    public static void main(String[] args) {
        Device phone = new Smartphone("Galaxy", "Android");
        Device laptop = new Laptop("MacBook", 16);

        phone.info();
        phone.start();

        laptop.info();
        laptop.start();
    }
}