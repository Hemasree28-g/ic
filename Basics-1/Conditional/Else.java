import java.util.Scanner;

public class Else {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student marks:");
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade A");
        }
        else if (marks >= 75 && marks < 90) {
            System.out.println("Grade B");
        }
        else if (marks >= 60 && marks < 75) {
            System.out.println("Grade C");
        }
        else if (marks >= 35 && marks < 60) {
            System.out.println("Grade D");
        }
        else if (marks >= 0 && marks < 35) {
            System.out.println("Fail");
        }
        else {
            System.out.println("Invalid Marks");
        }

        sc.close();
    }
}