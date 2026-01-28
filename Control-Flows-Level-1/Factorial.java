import java.util.Scanner;

class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n >= 0) {
            long factorial = 1;
            int i = 1;

            while (i <= n) {
                factorial = factorial * i;
                i++;
            }

            System.out.println("Factorial of " + n + " is " + factorial);
        } else {
            System.out.println("The number " + n + " is not a positive integer");
        }
    }
}