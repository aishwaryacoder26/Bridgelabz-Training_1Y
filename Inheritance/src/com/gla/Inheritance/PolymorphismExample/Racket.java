package com.gla.Inheritance.PolymorphismExample;

public class Racket extends Equipment {
    private String gripType;

    public Racket(String name, String gripType) {
        super(name);
        this.gripType = gripType;
    }

    public String getGripType() {
        return gripType;
    }

    public void setGripType(String gripType) {
        this.gripType = gripType;
    }

    @Override
    public void use() {
        System.out.println(getName() + " is being used with " + gripType + " grip.");
    }
}