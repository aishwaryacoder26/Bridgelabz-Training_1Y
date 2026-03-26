package com.gla.Interface.StaticMethods.conversion;

public class ConversionTest {
    public static void main(String[] args) {
        double km = 10;
        double kg = 5;

        System.out.println(km + " km = " + UnitConverter.kmToMiles(km) + " miles");
        System.out.println(kg + " kg = " + UnitConverter.kgToLbs(kg) + " lbs");
    }
}