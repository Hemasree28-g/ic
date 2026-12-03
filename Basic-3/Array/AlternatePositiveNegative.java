public class AlternatePositiveNegative {
    public static void main(String[] args) {

        int[] arr = {1, 2, -3, -4, 5, -6, 7, -8};

        int[] result = new int[arr.length];

        int pos = 0;
        int neg = 1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= 0) {
                if (pos < arr.length) {
                    result[pos] = arr[i];
                    pos = pos + 2;
                }
            } 
            else {
                if (neg < arr.length) {
                    result[neg] = arr[i];
                    neg = neg + 2;
                }
            }
        }

        System.out.println("Rearranged Array:");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}