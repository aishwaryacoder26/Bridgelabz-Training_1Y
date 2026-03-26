package com.gla.Interface.MarkerInterfaces.cloning;

public class CloneTest {
    public static void main(String[] args) {
        try {
            Prototype p1 = new Prototype(10);
            Prototype p2 = (Prototype) p1.clone();

            System.out.println("Original value: " + p1.value);
            System.out.println("Cloned value: " + p2.value);
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported");
        }
    }
}