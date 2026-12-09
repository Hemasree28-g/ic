public class BruteA {
    public static void main(String[] args) {
        int[] arr = {101, 205, 301, 205, 405, 101, 501};
        System.out.println("Duplicate elements:");
        for(int i= 0;i<arr.length;i++){
            boolean allready = false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    allready=true;
                    break;
                }
            }
            if(allready){
                continue;
            }
             for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }

    }
}

