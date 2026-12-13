package set3;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        String result="";
        int count =1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }else{
                result +=s.charAt(i-1)+""+count;
                count++;
            }
        }
        if(s.length()>0){
            result+=s.charAt(s.length()-1)+""+count;
        }
        System.out.println(result);
    }
    
}
