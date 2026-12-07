import java.util.Scanner;

public class Online {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter order amount:");
        double amount = sc.nextDouble();

        System.out.println("Enter delivery distance:");
        double distance = sc.nextDouble();

        System.out.println("Are you a premium member? (yes/no)");
        String member = sc.next();

        double charge;

        if (amount >= 1000 || member.equalsIgnoreCase("yes")) {
            charge = 0;
        }
        else if (distance <= 5) {
            charge = 30;
        }
        else if (distance <= 10) {
            charge = 50;
        }
        else {
            charge = 100;
        }

        System.out.println("Delivery Charge: Rs." + charge);
        System.out.println("Total Amount: Rs." + (amount + charge));

        sc.close();
    }
}