public class MaximumSuffixSum {
    public static void main(String[] args) {

        int[] arr = {2, -3, 5, 4, -1};

        int suffixSum = 0;
        int maxSuffixSum = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {

            suffixSum += arr[i];

            if (suffixSum > maxSuffixSum) {
                maxSuffixSum = suffixSum;
            }
        }

        System.out.println("Maximum Suffix Sum: " + maxSuffixSum);
    }
}