import java.util.Scanner;

public class SumDigitsBrute {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        String str = String.valueOf(Math.abs(n));

        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            sum += str.charAt(i) - '0';
        }

        System.out.println("Sum of digits: " + sum);
    }
}