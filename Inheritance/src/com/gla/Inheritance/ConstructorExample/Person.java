package com.gla.Inheritance.ConstructorExample;
public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        initializePerson();
    }
    private void initializePerson() {
        System.out.println("Initializing person: " + name);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}