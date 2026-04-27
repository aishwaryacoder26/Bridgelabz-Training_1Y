package StaticImportDemonstration;

import static java.lang.Math.*;

public class StaticImportDemo {

    public static void main(String[] args) {

        System.out.println("Square Root of 25 = " + sqrt(25));
        System.out.println("2^3 = " + pow(2, 3));
        System.out.println("Max = " + max(10, 20));
        System.out.println("Min = " + min(10, 20));
        System.out.println("Absolute = " + abs(-15));
    }
}