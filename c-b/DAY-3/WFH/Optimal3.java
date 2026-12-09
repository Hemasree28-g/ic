public class Optimal3 {

    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > highest) {

                secondHighest = highest;
                highest = arr[i];

            } else if (arr[i] > secondHighest && arr[i] != highest) {

                secondHighest = arr[i];
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest distinct salary does not exist.");
        } else {
            System.out.println("Second Highest Salary: " + secondHighest);
        }
    }
}