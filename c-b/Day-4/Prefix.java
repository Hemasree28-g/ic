class Prefix{
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int [] preSum = new int[arr.length];
        preSum[0]=arr[0];
        for(int i=0;i<arr.length;i++){
            preSum[i]=preSum[i-1]+arr[i];
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(preSum[i]+" ");
        }
    }
}
//tc = O(n)
//sc =O(n)