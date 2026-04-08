package assignment14;
public class ShoppingCartTotal {

    public static void main(String[] args) {

        String[] prices = {"250", "499", "abc", "99"};

        int total = 0;

        for (String price : prices) {
            try {
                int value = Integer.parseInt(price);
                total += value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid price skipped: " + price);
            }
        }

        System.out.println("Total Price = " + total);
    }
}