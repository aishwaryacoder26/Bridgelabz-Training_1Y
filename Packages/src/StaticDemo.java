import static java.lang.Math.*;
import java.util.Scanner;

public class StaticDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Square Root of a: " + sqrt(a));
        System.out.println("Power (a^2): " + pow(a, 2));
        System.out.println("Maximum: " + max(a, b));
        System.out.println("Minimum: " + min(a, b));
        System.out.println("Absolute of a: " + abs(a));

        sc.close();
    }
}