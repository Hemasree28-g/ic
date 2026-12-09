import java.util.HashSet;

public class Optimal9 {

    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        // Store all elements
        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int start = 0;

        // Find the longest sequence
        for (int num : set) {

            // Check whether num is the starting element
            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {

                    current++;
                    length++;
                }

                if (length > maxLength) {

                    maxLength = length;
                    start = num;
                }
            }
        }

        System.out.println("Length: " + maxLength);

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = start; i < start + maxLength; i++) {

            System.out.print(i);

            if (i < start + maxLength - 1) {
                System.out.print(", ");
            }
        }
    }
}