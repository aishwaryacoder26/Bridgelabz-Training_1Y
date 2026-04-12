package com.gla;

public class Magazine extends LibraryItem implements Reservable {

    private boolean isAvailable = true;
    private String borrowerName;

    public Magazine(int id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 7;
    }

    @Override
    public void reserveItem(String user) {
        if (isAvailable) {
            isAvailable = false;
            borrowerName = user;
            System.out.println("Magazine reserved by " + user);
        } else {
            System.out.println("Magazine not available");
        }
    }

    @Override
    public boolean checkAvailability() {
        return isAvailable;
    }
}