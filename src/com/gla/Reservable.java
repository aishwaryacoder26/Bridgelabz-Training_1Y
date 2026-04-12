package com.gla;

public interface Reservable {
    void reserveItem(String user);
    boolean checkAvailability();
}