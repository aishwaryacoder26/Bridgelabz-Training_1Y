package com.gla.Level3;

import java.util.Scanner;

class NumberUtils {

    public static int countDigits(int num) {
        int count = 0;
        int temp = Math.abs(num);
        while (temp > 0) {
            temp /= 10;
            count++;
        }
        return count == 0 ? 1 : count;
    }

    public static int[] getDigitsArray(int num) {
        int n = Math.abs(num);
        int count = countDigits(n);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n /= 10;
        }
        return digits;
    }

    public static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    public static boolean compareArrays(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(int[] digits) {
        int[] reversed = reverseArray(digits);
        return compareArrays(digits, reversed);
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) {
            if (d == 0) {
                return true;
            }
        }
        return false;
    }
}

public class NumberUtilsTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int count = NumberUtils.countDigits(num);
        int[] digits = NumberUtils.getDigitsArray(num);

        System.out.println("Count of digits: " + count);

        System.out.print("Digits: ");
        for (int d : digits) {
            System.out.print(d + " ");
        }

        int[] reversed = NumberUtils.reverseArray(digits);

        System.out.print("\nReversed Digits: ");
        for (int d : reversed) {
            System.out.print(d + " ");
        }

        System.out.println("\nArrays Equal: " + NumberUtils.compareArrays(digits, reversed));
        System.out.println("Is Palindrome: " + NumberUtils.isPalindrome(digits));
        System.out.println("Is Duck Number: " + NumberUtils.isDuckNumber(digits));
    }
}