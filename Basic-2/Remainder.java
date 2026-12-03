import java.util.Scanner;
public class Remainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st no:");
        int a = sc.nextInt();
         System.out.println("enter 2st no:");
        int b = sc.nextInt();

        int rem=a%b;
        System.out.println(rem);
    }
}
