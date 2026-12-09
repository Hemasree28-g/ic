public class Brute9 {

    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];
            int length = 1;

            while (true) {

                boolean found = false;

                for (int j = 0; j < arr.length; j++) {

                    if (arr[j] == current + 1) {

                        current++;
                        length++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (length > maxLength) {

                maxLength = length;
                start = arr[i];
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