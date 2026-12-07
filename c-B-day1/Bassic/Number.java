
import java.util.Scanner;

public class Number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a three-digit number:");
        int n = sc.nextInt();

        String[] ones = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
            "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        if (n < 100 || n > 999) {
            System.out.println("Please enter a three-digit number");
        } else {

            int hundreds = n / 100;
            int remainder = n % 100;

            System.out.print(ones[hundreds] + " Hundred ");

            if (remainder >= 10 && remainder <= 19) {
                System.out.print(teens[remainder - 10]);
            }
            else {
                int ten = remainder / 10;
                int one = remainder % 10;

                if (ten > 0) {
                    System.out.print(tens[ten] + " ");
                }

                if (one > 0) {
                    System.out.print(ones[one]);
                }
            }
        }

        sc.close();
    }
}