public class PreSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        // Calculate Prefix Sum
        for(int i = 1; i < arr.length; i++) {

            prefix[i] = prefix[i-1] + arr[i];

        }

        // Range Sum
        int L = 1;
        int R = 3;

        int sum = prefix[R] - prefix[L-1];

        System.out.println(sum);
    }
}