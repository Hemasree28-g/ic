
import java.util.Scanner;

public class Vehical {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (Bike/Car/Truck):");
        String type = sc.next();

        System.out.println("Enter vehicle age:");
        int age = sc.nextInt();

        System.out.println("Enter engine capacity (CC):");
        int cc = sc.nextInt();

        double premium = 0;

        if (type.equalsIgnoreCase("Bike")) {
            premium = 2000;
        }
        else if (type.equalsIgnoreCase("Car")) {
            premium = 5000;
        }
        else if (type.equalsIgnoreCase("Truck")) {
            premium = 10000;
        }
        else {
            System.out.println("Invalid Vehicle Type");
            sc.close();
            return;
        }

        if (age > 10) {
            premium = premium + 2000;
        }

        if (cc > 1500) {
            premium = premium + 3000;
        }

        System.out.println("Vehicle Type: " + type);
        System.out.println("Insurance Premium: Rs." + premium);

        sc.close();
    }
}