package com.gla.Inheritance.ConstructorExample;
public class TestSchool {
    public static void main(String[] args) {
        Student s = new Student("Alice", 14, "8th Grade");
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Grade: " + s.getGrade());
    }
}