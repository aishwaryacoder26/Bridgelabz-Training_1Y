package com.gla;

import java.util.ArrayList;

public class LibraryApp {

    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book(101, "Java Basics", "James Gosling"));
        items.add(new Magazine(102, "Tech Today", "Editorial Team"));
        items.add(new DVD(103, "Inception", "Christopher Nolan"));

        for (LibraryItem item : items) {
            System.out.println("---------------");
            item.getItemDetails();

            System.out.println("Loan Duration: " + item.getLoanDuration() + " days");

            if (item instanceof Reservable) {
                Reservable r = (Reservable) item;

                if (r.checkAvailability()) {
                    r.reserveItem("Aman");
                } else {
                    System.out.println("Item already reserved");
                }
            }
        }
    }
}