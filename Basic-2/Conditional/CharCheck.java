import java.util.Scanner;
public class CharCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if(ch>='A'&&ch<='B'){
            System.out.println("is uppercase");
        }
        else if(ch>='a'&&ch<='b'){
            System.out.println("is Lowercase");
        }
        if(ch>='0'&&ch<='9'){
            System.out.println("is digit");
        }
        else{
            System.out.println("spechial ");
        }
        sc.close();
    }
}
