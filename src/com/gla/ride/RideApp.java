package com.gla.ride;

public class RideApp {
    public static void main(String[] args) {

        Vehicle v1 = new Car(1, "Amit", 15);
        Vehicle v2 = new Bike(2, "Ravi", 8);
        Vehicle v3 = new Auto(3, "Suresh", 10);

        double distance = 10;

        calculateRide(v1, distance);
        calculateRide(v2, distance);
        calculateRide(v3, distance);
    }
    public static void calculateRide(Vehicle v, double distance) {
        System.out.println("\n--- Ride Details ---");
        v.getVehicleDetails();

        v.updateLocation("Delhi");
        v.getCurrentLocation();

        System.out.println("Fare for " + distance + " km = ₹" + v.calculateFare(distance));
    }
}