import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        int evenCount = 0;
        int oddCount = 0;

        int[] arr = new int[n];

        System.out.println("Enter the elements:");

        for (int i = 0; i < arr.length; i++) {

            arr[i] = sc.nextInt();

            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);

        sc.close();
    }
}
//time = O(n)
//space = O(n)