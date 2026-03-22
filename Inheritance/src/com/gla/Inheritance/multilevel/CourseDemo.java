package com.gla.Inheritance.multilevel;

public class CourseDemo {

    public static void main(String[] args) {

        Course c = new Course("Java Basics", 6);
        Course oc = new OnlineCourse("Python Course", 8, "Coursera", true);
        Course pc = new PaidOnlineCourse("Full Stack Dev", 12, "Udemy", true, 5000, 20);

        System.out.println("Basic Course:");
        c.displayInfo();

        System.out.println("\nOnline Course:");
        oc.displayInfo();

        System.out.println("\nPaid Online Course:");
        pc.displayInfo();
    }
}