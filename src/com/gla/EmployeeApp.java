package com.gla;

import java.util.ArrayList;

public class EmployeeApp {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        FullTimeEmployee emp1 = new FullTimeEmployee(101, "Rahul", 50000);
        emp1.assignDepartment("IT");

        PartTimeEmployee emp2 = new PartTimeEmployee(102, "Aman", 200, 100);
        emp2.assignDepartment("HR");

        employees.add(emp1);
        employees.add(emp2);
        for (Employee emp : employees) {
            System.out.println("---------------");
            emp.displayDetails();
        }
    }
}