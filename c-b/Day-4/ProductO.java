public class ProductO {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};
        int n = arr.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Calculate prefix products
        prefix[0] = 1;

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * arr[i - 1];
        }

        // Calculate suffix products
        suffix[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * arr[i + 1];
        }

        // Calculate final product
        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] * suffix[i] + " ");
        }
    }
}