package com.gla.ride;

public abstract class Vehicle implements GPS {
    private int vehicleId;
    private String driverName;
    private double ratePerKm;

    private String currentLocation;

    public Vehicle(int vehicleId, String driverName, double ratePerKm) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    public abstract double calculateFare(double distance);

    public void getVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Driver: " + driverName);
        System.out.println("Rate/km: ₹" + ratePerKm);
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    @Override
    public void getCurrentLocation() {
        System.out.println("Current Location: " + currentLocation);
    }

    @Override
    public void updateLocation(String location) {
        this.currentLocation = location;
    }
}