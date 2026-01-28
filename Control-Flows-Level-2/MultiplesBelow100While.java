import java.util.Scanner;

public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number < 1 || number >= 100) {
            System.out.println("Please enter a positive integer less than 100.");
        } else {
            int counter = 100;

            while (counter > 1) {
                counter--;
                if (counter % number != 0) {
                    continue;
                }
                System.out.println(counter);
            }
        }

        sc.close();
    }
}