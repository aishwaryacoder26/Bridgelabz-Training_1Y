package com.gla.Level3;

import java.util.Scanner;

class NumberChecker {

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

    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += d;
        }
        return sum;
    }

    public static double sumOfSquares(int[] digits) {
        double sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, 2);
        }
        return sum;
    }

    public static boolean isHarshad(int num, int[] digits) {
        int sum = sumOfDigits(digits);
        if (sum == 0) return false;
        return num % sum == 0;
    }

    public static int[][] digitFrequency(int[] digits) {
        int[] freq = new int[10];

        for (int d : digits) {
            freq[d]++;
        }

        int count = 0;
        for (int f : freq) {
            if (f > 0) count++;
        }

        int[][] result = new int[count][2];
        int index = 0;

        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                result[index][0] = i;
                result[index][1] = freq[i];
                index++;
            }
        }

        return result;
    }
}

public class TestNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int count = NumberChecker.countDigits(num);
        int[] digits = NumberChecker.getDigitsArray(num);

        System.out.println("Count of digits: " + count);

        System.out.print("Digits: ");
        for (int d : digits) {
            System.out.print(d + " ");
        }

        System.out.println("\nSum of digits: " + NumberChecker.sumOfDigits(digits));
        System.out.println("Sum of squares: " + NumberChecker.sumOfSquares(digits));
        System.out.println("Is Harshad Number: " + NumberChecker.isHarshad(num, digits));

        int[][] freq = NumberChecker.digitFrequency(digits);

        System.out.println("Digit Frequency:");
        for (int i = 0; i < freq.length; i++) {
            System.out.println(freq[i][0] + " -> " + freq[i][1]);
        }

        sc.close();
    }
}