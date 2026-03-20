package com.gla.Level2;

import java.util.Scanner;

class UnitConverter {

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        double fahrenheit2celsius = (fahrenheit - 32) * 5 / 9;
        return fahrenheit2celsius;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        double celsius2fahrenheit = (celsius * 9 / 5) + 32;
        return celsius2fahrenheit;
    }

    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592;
        return pounds * pounds2kilograms;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462;
        return kilograms * kilograms2pounds;
    }

    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541;
        return gallons * gallons2liters;
    }

    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172;
        return liters * liters2gallons;
    }
}

public class TestUnitConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double f = sc.nextDouble();

        System.out.print("Enter Celsius: ");
        double c = sc.nextDouble();

        System.out.print("Enter Pounds: ");
        double p = sc.nextDouble();

        System.out.print("Enter Kilograms: ");
        double k = sc.nextDouble();

        System.out.print("Enter Gallons: ");
        double g = sc.nextDouble();

        System.out.print("Enter Liters: ");
        double l = sc.nextDouble();

        System.out.println("Fahrenheit to Celsius: " + UnitConverter.convertFahrenheitToCelsius(f));
        System.out.println("Celsius to Fahrenheit: " + UnitConverter.convertCelsiusToFahrenheit(c));
        System.out.println("Pounds to Kilograms: " + UnitConverter.convertPoundsToKilograms(p));
        System.out.println("Kilograms to Pounds: " + UnitConverter.convertKilogramsToPounds(k));
        System.out.println("Gallons to Liters: " + UnitConverter.convertGallonsToLiters(g));
        System.out.println("Liters to Gallons: " + UnitConverter.convertLitersToGallons(l));

        sc.close();
    }
}