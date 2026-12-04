
public class Move{

    public static void main(String[] args) {

        int[] arr = {0, 5, 0, 3, 12, 0, 8};

        int index = 0;

        // Move non-zero elements
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining places with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        // Print array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}