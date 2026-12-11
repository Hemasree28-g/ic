import java.util.*;
public  class ReplaceRank{
    public static void main(String[] args) {
        int[] arr ={40,10,20,30,20};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        HashMap<Integer,Integer> map = new HashMap<>();
        int rank = 1;
        for(int num:sorted){
            if(!map.containsKey(num)){
                map.put(num, rank++);
            }
        }
          for (int i = 0; i < arr.length; i++) {
            arr[i] = map.get(arr[i]);
        }
         System.out.println(Arrays.toString(arr));
    }
}
//tc=O(n log n)
//sc=O(n)