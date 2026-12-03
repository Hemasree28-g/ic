import java.util.Scanner;

public class DiscountBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bill amount: ");
        double bill = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();
        double discountAmount = (bill * discount) / 100;
        double totalBill = bill - discountAmount;
        System.out.println("Original Bill: " + bill);
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Bill Amount: " + totalBill);

        sc.close();
    }
}