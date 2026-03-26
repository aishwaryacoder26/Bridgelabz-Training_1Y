package com.gla.Interface.rentalvehicles;

public class RentalTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Bike(), new Bus()};

        System.out.println("Renting all vehicles:");
        for (Vehicle v : vehicles) v.rent();

        System.out.println("\nReturning all vehicles:");
        for (Vehicle v : vehicles) v.returnVehicle();
    }
}