package com.gla.Interface.DefaultMethods.vehicle;

public class VehicleDashboardTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new ElectricCar()};

        for (Vehicle v : vehicles) {
            v.displaySpeed();
            v.displayBattery();
        }
    }
}