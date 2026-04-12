package com.gla;

public class Book extends LibraryItem implements Reservable {

    private boolean isAvailable = true;
    private String borrowerName;

    public Book(int id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 14;
    }

    @Override
    public void reserveItem(String user) {
        if (isAvailable) {
            isAvailable = false;
            borrowerName = user;
            System.out.println("Book reserved by " + user);
        } else {
            System.out.println("Book not available");
        }
    }

    @Override
    public boolean checkAvailability() {
        return isAvailable;
    }
}