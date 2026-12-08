import java.util.Scanner;

public class ArmstrongBrute {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not Armstrong");
            return;
        }

        int temp = n;
        int count = 0;

        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        int[] digits = new int[count];

        temp = n;

        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {

            int power = 1;

            for (int j = 1; j <= count; j++) {
                power *= digits[i];
            }

            sum += power;
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
}