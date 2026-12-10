public class MinPrefixSuffix {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 2};

        int totalSum = 0;

        // Calculate total sum
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        int minDifference = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            int difference = Math.abs(leftSum - rightSum);

            if (difference < minDifference) {
                minDifference = difference;
                minIndex = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Minimum Difference Index: " + minIndex);
        System.out.println("Minimum Difference: " + minDifference);
    }
}