import  java.util.Scanner;
public class ValidTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a:");
        int a = sc.nextInt();
        System.out.println("enter b:");
        int b = sc.nextInt();
        System.out.println("enter c:");
        int c = sc.nextInt();
        if(a > 0 && b > 0 && c > 0 &&a + b > c && a + c > b && b + c > a)
        {
            System.out.println("Is Valid");
        }
        else{
            System.out.println("Is not valid");
        }
    }
}
