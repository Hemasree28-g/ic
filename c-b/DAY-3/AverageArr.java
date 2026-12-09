
import java.util.Scanner;

public class AverageArr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be greater than 0");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        int sum = 0;

        System.out.println("Enter the elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        System.out.println("Average = " + average);
        sc.close();
    }
}
//time = O(n)
//Space = O(n)
