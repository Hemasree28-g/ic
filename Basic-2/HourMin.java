import java.util.*;
public class HourMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter min");
        int min = sc.nextInt();

        int hours = min/60;
        int remainningmins = min%60;
        System.out.println("hours:"+hours);
        System.out.println(" Remaining Mins:"+remainningmins);
    }    
}
