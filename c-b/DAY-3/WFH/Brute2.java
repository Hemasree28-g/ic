public class Brute2 {
    public static void main(String[] args) {
        int[] arr={10,20,35,40,50,60};
        int target = 90;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target){
                System.out.println(arr[i]+"+"+arr[j]+"="+target);
            }
            }
        }
    }
}
//time 	O(N²)
//space O(1)

