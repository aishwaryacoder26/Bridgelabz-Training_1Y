package com.gla.ExceptionHandling;

public class ArrayExample {
    public static void main(String[] args) {

        try {
            int[] arr = {10, 20, 30, 40};

            int index = 2;

            System.out.println("Value at index " + index + ": " + arr[index]);
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index!");
        }

        catch (NullPointerException e) {
            System.out.println("Array is not initialized!");
        }

        finally {
            System.out.println("Program executed.");
        }
    }
}