package com.gla.Inheritance.EncapsulationExample;

public class Manager extends Employee {

    private String department;

    public Manager(String name, double salary, String department) {
        super(name, salary); // Using superclass constructor
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    @Override
    public void displayInfo() {
        System.out.println("Manager: " + getName() + ", Salary: ₹" + getSalary() + ", Department: " + department);
    }
}