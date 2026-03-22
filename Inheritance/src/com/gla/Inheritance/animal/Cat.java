package com.gla.Inheritance.animal;

public class Cat extends Animal {

    Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow");
    }
}