package com.gla.Interface.MarkerInterfaces.cloning;

public class Prototype implements Cloneable {
    int value;

    public Prototype(int value) {
        this.value = value;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}