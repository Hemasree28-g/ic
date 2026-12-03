import java.util.Scanner;
public class TotalPrize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the qunantity:");
        double qunantity = sc.nextDouble();
        System.out.println("Enter the unit:");
        double unit = sc.nextDouble();
        double total = qunantity*unit;
        System.out.println(total);
    }
}
