public class MidSum {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int totalsum=0;
        for(int num:arr){
            totalsum +=num;
        }
        int leftSum = 0;
        for(int i=0;i<arr.length;i++){
            int rightSum = totalsum - leftSum-arr[i];
            if(leftSum==rightSum){
                System.out.println(i);
                return;
            }
            leftSum +=arr[i];
        }
        System.out.println("NO equilibrium index");
    }
}
