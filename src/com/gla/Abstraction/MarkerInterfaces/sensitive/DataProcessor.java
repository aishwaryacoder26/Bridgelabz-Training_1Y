package com.gla.Interface.MarkerInterfaces.sensitive;

public class DataProcessor {
    public static void process(Object obj) {
        if (obj instanceof SensitiveData) {
            System.out.println("Encrypting sensitive data: " + obj.getClass().getSimpleName());
        } else {
            System.out.println("Normal data: " + obj.getClass().getSimpleName());
        }
    }
}