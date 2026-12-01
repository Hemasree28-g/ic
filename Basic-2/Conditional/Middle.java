import java.util.Scanner;
public class Middle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a:");
        int a = sc.nextInt();
        System.out.println("enter b:");
        int b = sc.nextInt();
        System.out.println("enter c:");
        int c = sc.nextInt();

        if((a>b&&a<c)&&(a<b&&a>c)){
            System.out.println("a is middle");
        }
        else if((b>a&&b<c)&&(b<a&&b>c))
        {
            System.out.println("b is middle");
        }
        else{
            System.out.println("c is middle");
        }
    }
}
