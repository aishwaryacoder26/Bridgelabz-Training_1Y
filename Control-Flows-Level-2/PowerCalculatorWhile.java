import java.util.Scanner;

public class PowerCalculatorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int power = sc.nextInt();
        int result = 1;
        int counter = 0;

        if (number < 0 || power < 0) {
            System.out.println("Please enter positive integers.");
        } else {
            while (counter < power) {
                result *= number;
                counter++;
            }
            System.out.println(result);
        }

        sc.close();
    }
}