package com.gla;

import java.util.ArrayList;

public class VehicleApp {

    public static void main(String[] args) {

        ArrayList<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("UP14AB1234", 2000, "CAR123"));
        vehicles.add(new Bike("UP14XY5678", 500, "BIKE456"));
        vehicles.add(new Truck("UP78TR9999", 4000, "TRUCK789"));

        int days = 3;

        for (Vehicle v : vehicles) {
            System.out.println("---------------");
            v.displayDetails();

            double rentalCost = v.calculateRentalCost(days);
            System.out.println("Rental Cost (" + days + " days): " + rentalCost);

            if (v instanceof Insurable) {
                double insurance = ((Insurable) v).calculateInsurance();
                System.out.println(((Insurable) v).getInsuranceDetails());
                System.out.println("Insurance Cost: " + insurance);
            }
        }
    }
}