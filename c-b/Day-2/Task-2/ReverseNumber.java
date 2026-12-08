import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        long num = Math.abs((long) n);

        long reverse = 0;

        while (num > 0) {

            long digit = num % 10;

            reverse = reverse * 10 + digit;

            num = num / 10;
        }

        if (n < 0) {
            reverse = -reverse;
        }

        System.out.println("Reverse: " + reverse);
    }
}