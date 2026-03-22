package com.gla.Inheritance.ConstructorExample;
public class Student extends Person {
    private String grade;
    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
        System.out.println("Student constructor called: " + name + ", Grade: " + grade);
    }
    public String getGrade() {
        return grade;
    }
}