import java.util.Arrays;
import java.util.ArrayDeque;
import java.util.Deque;

public class Optimal11 {

    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        int n = arr.length;

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove expired indices
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] <= arr[i]) {

                deque.pollLast();
            }

            // Add current index
            deque.offerLast(i);

            // Store maximum after the first complete window
            if (i >= k - 1) {
                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}