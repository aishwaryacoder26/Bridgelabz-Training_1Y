package com.gla.Level1;

import java.util.Scanner;

public class CharArrayComparison {

    public static char[] getCharsManually(String str) {
        char[] arr = new char[str.length()];

        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }

        return arr;
    }

    public static boolean compareArrays(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) return false;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        char[] manualArray = getCharsManually(str);
        char[] builtInArray = str.toCharArray();

        System.out.print("Manual char array: ");
        for (char c : manualArray) {
            System.out.print(c + " ");
        }

        System.out.print("\nBuilt-in char array: ");
        for (char c : builtInArray) {
            System.out.print(c + " ");
        }

        boolean result = compareArrays(manualArray, builtInArray);

        if (result) {
            System.out.println("\nBoth arrays are equal");
        } else {
            System.out.println("\nArrays are NOT equal");
        }
    }
}