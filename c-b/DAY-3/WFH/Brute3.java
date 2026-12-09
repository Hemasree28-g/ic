public class Brute3 {

    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};
        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        int highest = arr[arr.length - 1];

        for (int i = arr.length - 2; i >= 0; i--) {

            if (arr[i] != highest) {

                System.out.println("Second Highest Salary: " + arr[i]);
                return;
            }
        }

        System.out.println("Second highest distinct salary does not exist.");
    }
}