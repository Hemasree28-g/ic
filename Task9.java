package set1;
public class Task9 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;
        int start = 0;
        int sum = 0;
        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];
            while (sum > target && start <= end) {
                sum -= arr[start];
                start++;
            }
            if (sum == target) {
                for (int i = start; i <= end; i++) {
                    System.out.print(arr[i] + " ");
                }
                return;
            }
        }
        System.out.println("No subarray found");
    }
}
