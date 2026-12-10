public class SplitEqualSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 5};

        int totalSum = 0;

        // Calculate total sum
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < arr.length - 1; i++) {

            leftSum += arr[i];

            if (leftSum == totalSum - leftSum) {

                System.out.println("Array can be divided into two equal sum parts.");

                System.out.println("First Part:");

                for (int j = 0; j <= i; j++) {
                    System.out.print(arr[j] + " ");
                }

                System.out.println("\nSecond Part:");

                for (int j = i + 1; j < arr.length; j++) {
                    System.out.print(arr[j] + " ");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Array cannot be divided into two equal sum parts.");
        }
    }
}