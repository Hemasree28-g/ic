package set3;
import java.util.*;
public class Task2 {
    static  int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 2 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int g=gcd(a,b);
        int l=(a/g)*b;
        System.out.println("gcd="+g);
        System.out.println("lcm="+l);
    }
}
