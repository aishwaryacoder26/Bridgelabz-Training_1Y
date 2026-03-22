package com.gla.Inheritance.delegation;

public class TestGadgets {
    public static void main(String[] args) {
        Phone phone = new Phone("iPhone", "iOS", 12);
        LaptopDevice laptop = new LaptopDevice("Dell", 16);

        phone.info();
        phone.start();
        phone.takePhoto();

        laptop.info();
        laptop.start();
    }
}