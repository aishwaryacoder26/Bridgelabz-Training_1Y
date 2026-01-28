import java.util.Scanner;

public class PowerCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int power = sc.nextInt();
        int result = 1;

        if (number < 0 || power < 0) {
            System.out.println("Please enter positive integers.");
        } else {
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(result);
        }

        sc.close();
    }
}