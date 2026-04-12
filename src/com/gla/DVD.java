package com.gla;

public class DVD extends LibraryItem implements Reservable {

    private boolean isAvailable = true;
    private String borrowerName;

    public DVD(int id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 5;
    }

    @Override
    public void reserveItem(String user) {
        if (isAvailable) {
            isAvailable = false;
            borrowerName = user;
            System.out.println("DVD reserved by " + user);
        } else {
            System.out.println("DVD not available");
        }
    }

    @Override
    public boolean checkAvailability() {
        return isAvailable;
    }
}