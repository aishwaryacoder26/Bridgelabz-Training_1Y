package com.gla.Level3;

import java.util.Scanner;

class NumberClassifier {

    public static int sumOfProperDivisors(int num) {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static boolean isPerfect(int num) {
        return sumOfProperDivisors(num) == num;
    }

    public static boolean isAbundant(int num) {
        return sumOfProperDivisors(num) > num;
    }

    public static boolean isDeficient(int num) {
        return sumOfProperDivisors(num) < num;
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrong(int num) {
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == num;
    }
}

public class NumberClassifierTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Perfect Number: " + NumberClassifier.isPerfect(num));
        System.out.println("Abundant Number: " + NumberClassifier.isAbundant(num));
        System.out.println("Deficient Number: " + NumberClassifier.isDeficient(num));
        System.out.println("Strong Number: " + NumberClassifier.isStrong(num));
    }
}