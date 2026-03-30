package com.gla.ExceptionHandling;

public class FinallyExample {
    public static void main(String[] args) {

        try {
            int num1 = 10;
            int num2 = 0;

            int result = num1 / num2;

            System.out.println("Result: " + result);
        }

        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }

        finally {
            System.out.println("Operation completed");
        }
    }
}