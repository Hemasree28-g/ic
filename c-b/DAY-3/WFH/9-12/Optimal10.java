public class Optimal10 {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int k = 2;
        int n = arr.length;

        k = k % n;

        // Reverse complete array
        reverse(arr, 0, n - 1);

        // Reverse first K elements
        reverse(arr, 0, k - 1);

        // Reverse remaining elements
        reverse(arr, k, n - 1);

        System.out.println("Rotated Array: " + java.util.Arrays.toString(arr));
    }

    public static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];

            arr[start] = arr[end];

            arr[end] = temp;

            start++;
            end--;
        }
    }
}