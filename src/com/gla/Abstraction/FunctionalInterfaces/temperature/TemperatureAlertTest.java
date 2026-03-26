package com.gla.Interface.FunctionalInterfaces.temperature;

import java.util.function.Predicate;

public class TemperatureAlertTest {
    public static void main(String[] args) {
        Predicate<Double> highTemperature = temp -> temp > 37.5;

        double[] temperatures = {36.6, 38.2, 37.0, 39.1};

        for (double t : temperatures) {
            if (highTemperature.test(t)) {
                System.out.println("Alert! High temperature: " + t);
            } else {
                System.out.println("Temperature normal: " + t);
            }
        }
    }
}