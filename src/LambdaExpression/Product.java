package LambdaExpression;

public class Product {
    String name;
    double price;
    double rating;
    double discount;

    public Product(String name, double price, double rating, double discount) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.discount = discount;
    }

    public void display() {
        System.out.println(name + " | Price: " + price +
                " | Rating: " + rating +
                " | Discount: " + discount + "%");
    }
}