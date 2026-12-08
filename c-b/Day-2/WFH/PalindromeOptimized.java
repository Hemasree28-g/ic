import java.util.Scanner;

public class PalindromeOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int original = n;
        boolean isPalindrome = true;

        if (n < 0) {
            isPalindrome = false;
        } else {
            int divisor = 1;

            while (n / divisor >= 10) {
                divisor *= 10;
            }

            while (n > 0) {

                int first = n / divisor;
                int last = n % 10;

                if (first != last) {
                    isPalindrome = false;
                    break;
                }

                n = (n % divisor) / 10;
                divisor /= 100;
            }
        }

        if (isPalindrome) {
            System.out.println(original + " is Palindrome");
        } else {
            System.out.println(original + " is Not Palindrome");
        }
    }
}