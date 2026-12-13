package set1;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        int digits = 0;
        int sum = 0;
        if (temp == 0) {
            digits = 1;
        }
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, digits);
            temp = temp / 10;
        }
        if (sum == original) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}
