import java.util.Scanner;

public class Repeted {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        String s = String.valueOf(n);

        for (int i = 0; i < s.length(); i++) {

            int digit = s.charAt(i) - '0';

            for (int j = 0; j <= i; j++) {
                System.out.print(digit);
            }

            System.out.println();
        }

        sc.close();
    }
}