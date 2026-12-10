public class LeftRightSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int totalSum = 0;

        // Calculate total sum
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;

        // Calculate left sum and right sum
        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            System.out.println(
                "Index " + i +
                ": Left Sum = " + leftSum +
                ", Right Sum = " + rightSum
            );

            leftSum += arr[i];
        }
    }
}