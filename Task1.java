package set3;
import java.util.*;
public class Task1 {
    static int fib(int n){
        if(n==0||n==1)
            return n;
        return  fib(n-1)+fib(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter N:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println(fib(i)+" ");
        }
    }
    
}
