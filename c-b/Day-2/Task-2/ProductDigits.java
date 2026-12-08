import java.util.Scanner;

public class ProductDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        long num = Math.abs((long) n);

        int product = 1;

        if (num == 0) {
            product = 0;
        }

        while (num > 0) {

            int digit = (int) (num % 10);

            product = product * digit;

            num = num / 10;
        }

        System.out.println("Product of digits: " + product);
    }
}