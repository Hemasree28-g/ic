import java.util.Scanner;

public class CountOcc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number to search:");
        int num = sc.nextInt();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == num) {
                count++;
            }
        }

        System.out.println(num + " appears " + count + " times.");

        sc.close();
    }
}
//auxiliary space O(1)
//time O(n)