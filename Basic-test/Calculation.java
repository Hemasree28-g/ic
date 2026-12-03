import java.util.Scanner;

class Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cost price: ");
        double cp = sc.nextDouble();

        System.out.print("Enter profit percentage: ");
        double profit = sc.nextDouble();

        double sp = cp + (cp * profit / 100);

        System.out.println("Selling Price = " + sp);
    }
}