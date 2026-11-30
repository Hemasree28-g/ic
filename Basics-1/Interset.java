
import java.util.Scanner;

public class Interset {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Principal amount:");
        double p = sc.nextDouble();

        System.out.println("Enter Time:");
        double t = sc.nextDouble();

        System.out.println("Enter Rate of interest:");
        double r = sc.nextDouble();

        double si = (p * t * r) / 100;

        System.out.println("Simple Interest = " + si);

        sc.close();
    }
}