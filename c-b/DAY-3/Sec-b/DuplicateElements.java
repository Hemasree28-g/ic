import java.util.Scanner;
import java.util.HashSet;

public class DuplicateElements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (!seen.add(arr[i])) {
                duplicates.add(arr[i]);
            }
        }

        System.out.println("Duplicate elements:");

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate elements found.");
        } else {
            for (int num : duplicates) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}
//time = O(n)
//space O(n)