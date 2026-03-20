package com.gla.Level3;

import java.util.Random;
import java.util.Scanner;

public class MatrixAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix (2 or 3): ");
        int n = sc.nextInt();

        int[][] M = createRandomMatrix(n, n);
        System.out.println("Matrix M:");
        printMatrix(M);

        System.out.println("Transpose of M:");
        printMatrix(transpose(M));

        if (n == 2) {
            int det = determinant2x2(M);
            System.out.println("Determinant: " + det);
            if (det != 0) {
                double[][] inv = inverse2x2(M);
                System.out.println("Inverse:");
                printMatrix(inv);
            } else {
                System.out.println("Inverse not possible (det=0).");
            }
        } else if (n == 3) {
            int det = determinant3x3(M);
            System.out.println("Determinant: " + det);
            if (det != 0) {
                double[][] inv = inverse3x3(M);
                System.out.println("Inverse:");
                printMatrix(inv);
            } else {
                System.out.println("Inverse not possible (det=0).");
            }
        }
    }

    public static int[][] createRandomMatrix(int rows, int cols) {
        Random rand = new Random();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(10);
            }
        }
        return matrix;
    }

    public static int[][] transpose(int[][] M) {
        int rows = M.length, cols = M[0].length;
        int[][] T = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                T[j][i] = M[i][j];
            }
        }
        return T;
    }

    public static int determinant2x2(int[][] M) {
        return M[0][0] * M[1][1] - M[0][1] * M[1][0];
    }
    public static int determinant3x3(int[][] M) {
        return M[0][0] * (M[1][1] * M[2][2] - M[1][2] * M[2][1])
                - M[0][1] * (M[1][0] * M[2][2] - M[1][2] * M[2][0])
                + M[0][2] * (M[1][0] * M[2][1] - M[1][1] * M[2][0]);
    }

    public static double[][] inverse2x2(int[][] M) {
        int det = determinant2x2(M);
        double[][] inv = new double[2][2];
        inv[0][0] = M[1][1] / (double) det;
        inv[0][1] = -M[0][1] / (double) det;
        inv[1][0] = -M[1][0] / (double) det;
        inv[1][1] = M[0][0] / (double) det;
        return inv;
    }

    public static double[][] inverse3x3(int[][] M) {
        int det = determinant3x3(M);
        double[][] inv = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[][] minor = new int[2][2];
                int r = 0;
                for (int row = 0; row < 3; row++) {
                    if (row == i) continue;
                    int c = 0;
                    for (int col = 0; col < 3; col++) {
                        if (col == j) continue;
                        minor[r][c++] = M[row][col];
                    }
                    r++;
                }
                int cofactor = determinant2x2(minor);
                inv[j][i] = (Math.pow(-1, i + j) * cofactor) / (double) det;
            }
        }
        return inv;
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double val : row) {
                System.out.printf("%8.3f", val);
            }
            System.out.println();
        }
    }
}






