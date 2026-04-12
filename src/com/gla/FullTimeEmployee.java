package com.gla;

public class FullTimeEmployee extends Employee implements Department {

    private String department;

    public FullTimeEmployee(int employeeId, String name, double baseSalary) {
        super(employeeId, name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary();
    }

    @Override
    public void assignDepartment(String departmentName) {
        this.department = departmentName;
    }

    @Override
    public void getDepartmentDetails() {
        System.out.println("Department: " + department);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Final Salary: " + calculateSalary());
        getDepartmentDetails();
    }
}