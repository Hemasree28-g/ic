import java.util.Scanner;

public class MarksPer{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Subject 1 marks: ");
        int s1 = sc.nextInt();
        System.out.print("Enter Subject 2 marks: ");
        int s2 = sc.nextInt();
        System.out.print("Enter Subject 3 marks: ");
        int s3 = sc.nextInt();
        System.out.print("Enter Subject 4 marks: ");
        int s4 = sc.nextInt();
        System.out.print("Enter Subject 5 marks: ");
        int s5 = sc.nextInt();
        int total = s1 + s2 + s3 + s4 + s5;
        double percentage = (total / 500.0) * 100;
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}
