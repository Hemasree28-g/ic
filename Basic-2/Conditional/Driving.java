import java.util.Scanner;
class Driving{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter age:");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("can  eligible driving");
        }
        else{
            System.out.println("can't eligible ");
        }
    }
}