public class Brute10 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int k = 2;
        int n = arr.length;
        k = k % n;
        for (int r = 0; r < k; r++) {
            int last = arr[n - 1];
            for (int i = n - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }
            arr[0] = last;
        }
        System.out.println("Rotated Array: " + java.util.Arrays.toString(arr));
    }
}