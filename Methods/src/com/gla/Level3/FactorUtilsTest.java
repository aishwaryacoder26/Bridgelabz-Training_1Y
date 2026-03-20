package com.gla.Level3;

import java.util.Scanner;

class FactorUtils {

    public static int[] getFactors(int num) {
        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }

    public static int getGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    public static int getSum(int[] factors) {
        int sum = 0;
        for (int f : factors) {
            sum += f;
        }
        return sum;
    }

    public static long getProduct(int[] factors) {
        long product = 1;
        for (int f : factors) {
            product *= f;
        }
        return product;
    }

    public static double getProductOfCubes(int[] factors) {
        double product = 1;
        for (int f : factors) {
            product *= Math.pow(f, 3);
        }
        return product;
    }
}

public class FactorUtilsTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] factors = FactorUtils.getFactors(num);

        System.out.print("Factors: ");
        for (int f : factors) {
            System.out.print(f + " ");
        }

        System.out.println("\nGreatest Factor: " + FactorUtils.getGreatestFactor(factors));
        System.out.println("Sum of Factors: " + FactorUtils.getSum(factors));
        System.out.println("Product of Factors: " + FactorUtils.getProduct(factors));
        System.out.println("Product of Cubes of Factors: " + FactorUtils.getProductOfCubes(factors));

        sc.close();
    }
}