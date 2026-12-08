import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        long num = Math.abs((long) n);

        int count = 0;

        if (num == 0) {
            count = 1;
        }

        while (num > 0) {
            count++;
            num = num / 10;
        }

        System.out.println("Number of digits: " + count);
    }
}