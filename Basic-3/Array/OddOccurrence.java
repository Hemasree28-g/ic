public class OddOccurrence {
    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 3, 2, 5, 5};

        int result = 0;

        for (int i = 0; i < arr.length; i++) {
            result = result ^ arr[i];
        }

        System.out.println("Element occurring odd number of times: " + result);
    }
}