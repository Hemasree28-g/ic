public class Small {
    public static void main(String[] args) {

        int[] arr = {3, 4, -1, 1};

        int i = 0;

        while (i < arr.length) {

            int correctIndex = arr[i] - 1;

            if (arr[i] > 0 &&
                arr[i] <= arr.length &&
                arr[i] != arr[correctIndex]) {

                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;

            } else {
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {

            if (arr[j] != j + 1) {
                System.out.println(j + 1);
                return;
            }
        }

        System.out.println(arr.length + 1);
    }
}