import java.util.*;
public class Si {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter principle:");
        int p=sc.nextInt();
        System.out.println("rate:");
        int r=sc.nextInt();
        System.out.println("time:");
        int t=sc.nextInt();
        int si=(p*r*t)/100;
        int total=si+p;
        System.out.println(total);
    }
}