package com.gla.Level3;

public class ZaraCompanyBonus {

    public static double[][] generateData(int size) {
        double[][] data = new double[size][2];

        for (int i = 0; i < size; i++) {
            double salary = 10000 + (Math.random() * 90000);
            int years = (int) (Math.random() * 10) + 1;

            data[i][0] = salary;
            data[i][1] = years;
        }
        return data;
    }

    public static double[][] calculate(double[][] data) {
        double[][] result = new double[data.length][3];

        for (int i = 0; i < data.length; i++) {
            double salary = data[i][0];
            int years = (int) data[i][1];

            double rate = (years > 5) ? 0.05 : 0.02;
            double bonus = salary * rate;
            double newSalary = salary + bonus;

            result[i][0] = salary;
            result[i][1] = bonus;
            result[i][2] = newSalary;
        }
        return result;
    }

    public static void display(double[][] data, double[][] result) {
        double totalOld = 0, totalBonus = 0, totalNew = 0;

        System.out.println("-------------------------------------------------------------");
        System.out.println("Emp\tOld Salary\tYears\tBonus\t\tNew Salary");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            double oldSalary = result[i][0];
            double bonus = result[i][1];
            double newSalary = result[i][2];
            int years = (int) data[i][1];

            totalOld += oldSalary;
            totalBonus += bonus;
            totalNew += newSalary;

            System.out.printf("%d\t%.2f\t\t%d\t%.2f\t\t%.2f\n",
                    (i + 1), oldSalary, years, bonus, newSalary);
        }

        System.out.println("-------------------------------------------------------------");
        System.out.printf("TOTAL\t%.2f\t\t\t%.2f\t\t%.2f\n",
                totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        int size = 10;

        double[][] data = generateData(size);
        double[][] result = calculate(data);

        display(data, result);
    }
}