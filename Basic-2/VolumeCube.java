import java.util.Scanner;
public class VolumeCube  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side of cube: ");
        int side = sc.nextInt();
        int volume = side*side * side;
        System.out.println(" VolumeCube: " +volume);
        sc.close();
    }
}