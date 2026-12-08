import java.util.Scanner;

public class ArrayElements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("First element: " + arr[0]);
        System.out.println("Middle element: " + arr[n / 2]);
        System.out.println("Last element: " + arr[n - 1]);
    }
}