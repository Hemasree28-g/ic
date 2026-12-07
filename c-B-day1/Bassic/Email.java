import java.util.Scanner;

public class Email{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter email address:");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');

        if (email.contains(" ")) {
            System.out.println("Invalid Email: Spaces are not allowed");
        }
        else if (at == -1 || at != lastAt) {
            System.out.println("Invalid Email: @ is missing or repeated");
        }
        else if (at == 0) {
            System.out.println("Invalid Email: Username is missing");
        }
        else if (dot == -1 || dot < at + 2) {
            System.out.println("Invalid Email: Domain or extension is missing");
        }
        else if (dot == email.length() - 1) {
            System.out.println("Invalid Email: Extension is missing");
        }
        else if (email.length() - dot - 1 < 2) {
            System.out.println("Invalid Email: Extension must contain at least 2 characters");
        }
        else {
            System.out.println("Valid Email Address");
        }

        sc.close();
    }
}