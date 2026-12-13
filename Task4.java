package set2;
public class Task4 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int n = arr.length + 1;
        int total = n * (n + 1) / 2;
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        int missing = total - sum;
        System.out.println("Missing Number: " + missing);
    }
}
