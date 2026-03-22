package com.gla.Inheritance.employee;

public class EmployeeDemo {

    public static void main(String[] args) {

        Employee e1 = new Manager("Aman", 101, 50000, 5);
        Employee e2 = new Developer("Riya", 102, 40000, "Java");
        Employee e3 = new Intern("Karan", 103, 15000, 6);

        System.out.println("Manager Details:");
        e1.displayDetails();

        System.out.println("\nDeveloper Details:");
        e2.displayDetails();

        System.out.println("\nIntern Details:");
        e3.displayDetails();
    }
}