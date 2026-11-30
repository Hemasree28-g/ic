import java.util.Scanner;
public class Ternary{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        String res = (x%2==0)?"Even":"odd";
        System.out.println(res);
    }
}