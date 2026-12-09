import java.util.HashSet;

public class Optimal2{
    public static void main(String[] args) {

        int[] arr = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (set.contains(complement)) {

                System.out.println(
                    complement + " + " + arr[i] + " = " + target
                );

                found = true;
                break;
            }

            set.add(arr[i]);
        }

        if (!found) {
            System.out.println("No pair found.");
        }
    }
}