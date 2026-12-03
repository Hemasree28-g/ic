import java.util.Scanner;
public class Longest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count = 1;
        int maxCount = 1;
        int start = 0;
        int maxStart = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                count++;
            } else {
                count = 1;
                start = i;
            }
            if (count > maxCount) {
                maxCount = count;
                maxStart = start;
            }
        }

        System.out.println("Longest Increasing Sequence:");
        for (int i = maxStart; i < maxStart + maxCount; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nLength: " + maxCount);
        sc.close();
    }
}