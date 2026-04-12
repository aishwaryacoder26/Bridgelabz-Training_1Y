package com.gla.ride;

public interface GPS {
    void getCurrentLocation();
    void updateLocation(String location);
}