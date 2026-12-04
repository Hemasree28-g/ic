public class Freq {
    public static void main(String[] args) {

        int[] arr = {2, 3, 2, 5, 3, 2, 5, 7};

        for (int i = 0; i < arr.length; i++) {

            boolean counted = false;

            // Check if element was already counted
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    counted = true;
                    break;
                }
            }

            if (counted)
                continue;

            int count = 1;

            // Count occurrences
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            System.out.println(arr[i] + " -> " + count + " times");
        }
    }
}