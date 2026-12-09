import java.util.Scanner;

public class SecondSmall {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Second smallest element does not exist.");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int small = 0;
        int secsmall = 0;

        boolean hasSmall = false;
        boolean hasSecSmall = false;

        for (int i = 0; i < arr.length; i++) {

            if (!hasSmall || arr[i] < small) {

                if (hasSmall) {
                    secsmall = small;
                    hasSecSmall = true;
                }

                small = arr[i];
                hasSmall = true;

            } else if (arr[i] != small &&
                       (!hasSecSmall || arr[i] < secsmall)) {

                secsmall = arr[i];
                hasSecSmall = true;
            }
        }

        if (hasSecSmall) {
            System.out.println("Second smallest: " + secsmall);
        } else {
            System.out.println("Second smallest distinct element does not exist.");
        }

        sc.close();
    }
//time=O(n)
//Space=O(n)