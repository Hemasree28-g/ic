package set2;
import java.util.Scanner;
public class ATMVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPIN = 1234;
        int attempts = 3;
        boolean success = false;

        while (attempts > 0) {

            System.out.print("Enter 4-digit PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPIN) {

                System.out.println("Access Granted");

                success = true;

                break;
            }
            else {

                attempts--;

                if (attempts > 0) {
                    System.out.println("Incorrect PIN");
                    System.out.println("Remaining Attempts: " + attempts);
                }
            }
        }

        if (success == false) {
            System.out.println("Account Temporarily Locked");
        }
    }
}