public class MaximumPrefixSum {
    public static void main(String[] args) {

        int[] arr = {2, -3, 5, 4, -1};

        int prefixSum = 0;
        int maxPrefixSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            if (prefixSum > maxPrefixSum) {
                maxPrefixSum = prefixSum;
            }
        }

        System.out.println("Maximum Prefix Sum: " + maxPrefixSum);
    }
}