public class Equil{
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 2};

        int totalSum = 0;
        int leftSum = 0;

        // Calculate total sum
        for (int i = 0; i < arr.length; i++) {
            totalSum = totalSum + arr[i];
        }

        // Find equilibrium index
        for (int i = 0; i < arr.length; i++) {

            totalSum = totalSum - arr[i];

            if (leftSum == totalSum) {
                System.out.println("Equilibrium Index: " + i);
                return;
            }

            leftSum = leftSum + arr[i];
        }

        System.out.println("No Equilibrium Index Found");
    }
}