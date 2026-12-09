import java.util.HashSet;

public class OptimalA {
    public static void main(String[] args) {

        int[] arr = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (!seen.add(arr[i])) {
                duplicates.add(arr[i]);
            }
        }

        System.out.print("Duplicate IDs: ");

        for (int num : duplicates) {
            System.out.print(num + " ");
        }
    }
}
//time = O(n)
//space=O(1)