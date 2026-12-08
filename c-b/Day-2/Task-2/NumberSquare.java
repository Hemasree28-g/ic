import java.util.Scanner;

public class NumberSquare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int square = n * n;

        System.out.println("Number: " + n);
        System.out.println("Square: " + square);
    }
}