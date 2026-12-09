import java.util.Arrays;

public class Brute11 {

    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        int n = arr.length;

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {

            int max = arr[i];

            for (int j = i; j < i + k; j++) {

                if (arr[j] > max) {
                    max = arr[j];
                }
            }

            result[i] = max;
        }

        System.out.println(Arrays.toString(result));
    }
}