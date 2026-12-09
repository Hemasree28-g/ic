public class Brute5 {

    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {

            int currentSum = 0;

            for (int j = i; j < arr.length; j++) {

                currentSum += arr[j];

                if (currentSum > maxSum) {

                    maxSum = currentSum;

                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Profit: " + maxSum);

        System.out.print("Subarray: [");

        for (int i = start; i <= end; i++) {

            System.out.print(arr[i]);

            if (i < end) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
//Time Complexity: O(N²)
// Auxiliary Space: O(1)