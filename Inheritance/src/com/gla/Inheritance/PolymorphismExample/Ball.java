package com.gla.Inheritance.PolymorphismExample;

public class Ball extends Equipment {
    private int bounceHeight;

    public Ball(String name, int bounceHeight) {
        super(name);
        this.bounceHeight = bounceHeight;
    }

    public int getBounceHeight() {
        return bounceHeight;
    }

    public void setBounceHeight(int bounceHeight) {
        this.bounceHeight = bounceHeight;
    }

    @Override
    public void use() {
        System.out.println(getName() + " is being thrown or kicked with bounce height " + bounceHeight);
    }
}