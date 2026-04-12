package com.gla;

import java.util.ArrayList;

public class ECommerceApp {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Electronics(101, "Laptop", 50000));
        products.add(new Clothing(102, "T-Shirt", 1000));
        products.add(new Groceries(103, "Rice", 2000));

        for (Product p : products) {
            System.out.println("---------------");
            p.displayDetails();

            double discount = p.calculateDiscount();
            double tax = 0;

            // Apply tax only if applicable
            if (p instanceof Taxable) {
                tax = ((Taxable) p).calculateTax();
                System.out.println(((Taxable) p).getTaxDetails());
            }

            double finalPrice = p.getPrice() + tax - discount;

            System.out.println("Discount: " + discount);
            System.out.println("Tax: " + tax);
            System.out.println("Final Price: " + finalPrice);
        }
    }
}