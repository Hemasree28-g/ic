public class SmallestPositive {
    public static void main(String[] args) {

        int[] arr = {3, 4, -1, 1};

        int num = 1;
        boolean found;

        while (true) {

            found = false;

            for (int i = 0; i < arr.length; i++) {

                if (arr[i] == num) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                break;
            }

            num++;
        }

        System.out.println("Smallest Missing Positive Integer: " + num);
    }
}