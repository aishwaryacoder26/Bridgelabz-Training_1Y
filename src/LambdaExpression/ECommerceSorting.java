package LambdaExpression;

import java.util.*;

public class ECommerceSorting {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 70000, 4.5, 10));
        products.add(new Product("Phone", 30000, 4.7, 15));
        products.add(new Product("Headphones", 2000, 4.2, 20));
        products.add(new Product("Smartwatch", 5000, 4.6, 5));

        System.out.println("Original List:");
        displayProducts(products);

        products.sort((p1, p2) -> Double.compare(p1.price, p2.price));
        System.out.println("\nSorted by Price:");
        displayProducts(products);
        products.sort((p1, p2) -> Double.compare(p2.rating, p1.rating));
        System.out.println("\nSorted by Rating:");
        displayProducts(products);

        products.sort((p1, p2) -> Double.compare(p2.discount, p1.discount));
        System.out.println("\nSorted by Discount:");
        displayProducts(products);
    }

    public static void displayProducts(List<Product> products) {
        for (Product p : products) {
            p.display();
        }
    }
}