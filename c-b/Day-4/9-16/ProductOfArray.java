public class ProductOfArray {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};

        int n = arr.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] result = new int[n];

        // Calculate Prefix
        prefix[0] = 1;

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * arr[i - 1];
        }

        // Calculate Suffix
        suffix[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * arr[i + 1];
        }

        // Calculate Result
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * suffix[i];
        }

        // Print Result
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}