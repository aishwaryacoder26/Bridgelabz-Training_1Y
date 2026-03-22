package com.gla.Inheritance.EncapsulationExample;

public class TestEmployee {
    public static void main(String[] args) {
        Employee e = new Employee("Alice", 50000);
        e.displayInfo();

        Manager m = new Manager("Bob", 80000, "IT");
        m.displayInfo();

        m.setSalary(90000);
        System.out.println("Updated Salary: ₹" + m.getSalary());
    }
}