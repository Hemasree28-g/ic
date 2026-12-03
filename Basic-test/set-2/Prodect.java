package set2;
import java.util.*;
public class Product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a num:");
        int num=sc.nextInt();
        num=Math.abs(num);
        int Product=1;
        if (num==0) {
            Product=0;
        }
        while(num>0){
            int digit=num%10;
            Product=Product*digit;
            num=num/10;
        }
        System.out.println("product of digits:"+product);
    }
    
}