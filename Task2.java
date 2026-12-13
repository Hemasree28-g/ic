package set4;
import java.util.Scanner;
public class Task2 {
    static long power(long x, int n) {
        if (n == 0)
            return 1;
        long half = power(x, n / 2);
        if (n % 2 == 0)
            return half * half;
        else
            return x * half * half;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X: ");
        long x = sc.nextLong();
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.println("Answer: " + power(x, n));
    }
}

