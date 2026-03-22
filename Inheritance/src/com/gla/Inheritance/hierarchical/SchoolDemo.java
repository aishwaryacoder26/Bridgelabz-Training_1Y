package com.gla.Inheritance.hierarchical;

public class SchoolDemo {

    public static void main(String[] args) {

        Person p1 = new Teacher("Mr. Sharma", 40, "Math");
        Person p2 = new Student("Aman", 18, "A");
        Person p3 = new Staff("Ravi", 35, "Administration");

        System.out.println("\n--- Teacher ---");
        ((Teacher) p1).displayRole();
        p1.displayDetails();

        System.out.println("\n--- Student ---");
        ((Student) p2).displayRole();
        p2.displayDetails();

        System.out.println("\n--- Staff ---");
        ((Staff) p3).displayRole();
        p3.displayDetails();
    }
}