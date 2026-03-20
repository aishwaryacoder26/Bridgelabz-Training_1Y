package com.gla.Level3;

import java.util.Scanner;

public class CharacterFrequency {

    public static String[][] findFrequency(String text) {
        int[] freq = new int[256];
        int length = 0;
        try {
            while (true) {
                text.charAt(length);
                length++;
            }
        } catch (IndexOutOfBoundsException e) {
        }

        for (int i = 0; i < length; i++) {
            freq[text.charAt(i)]++;
        }

        String[][] resultTemp = new String[length][2];
        int count = 0;

        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            if (freq[c] > 0) {
                resultTemp[count][0] = String.valueOf(c);
                resultTemp[count][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                count++;
            }
        }

        String[][] result = new String[count][2];
        for (int i = 0; i < count; i++) {
            result[i][0] = resultTemp[i][0];
            result[i][1] = resultTemp[i][1];
        }

        return result;
    }

    public static void displayResult(String[][] result) {
        System.out.printf("%-10s %-10s%n", "Character", "Frequency");
        System.out.println("----------------------");
        for (String[] row : result) {
            System.out.printf("%-10s %-10s%n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] result = findFrequency(input);
        displayResult(result);

        sc.close();
    }
}
