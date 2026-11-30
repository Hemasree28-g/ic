
import java.util.Scanner;

public class FinalBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product category:");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Groceries");

        int category = sc.nextInt();

        System.out.println("Enter product price:");
        double price = sc.nextDouble();

        double discount = 0;

        switch(category) {
            case 1:
                discount = price * 10 / 100;
                break;

            case 2:
                discount = price * 20 / 100;
                break;

            case 3:
                discount = price * 5 / 100;
                break;

            default:
                System.out.println("Invalid category");
                sc.close();
                return;
        }

        double bill = price - discount;

        System.out.println("Original Price = " + price);
        System.out.println("Discount = " + discount);
        System.out.println("Final Bill = " + bill);

        sc.close();
    }
}