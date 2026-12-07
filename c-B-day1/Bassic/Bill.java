import java.util.Scanner;
public class Bill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     double price, subtotal = 0;
        int quantity;
        for ( int i=0;i<=5;i++){
            System.out.println("enter the price:"+i+"price");
            price = sc.nextDouble();
            System.out.println("enter the quality:"+i+"quality");
            quantity = sc.nextInt();
            subtotal = subtotal + (price*quantity);
        }
        double gst = subtotal*18/100;
        double discount=0;
        if (subtotal>3000){
            discount=subtotal*5/100;
             double finalBill = subtotal + gst - discount;
        System.out.println("Subtotal: " + subtotal);
        System.out.println("GST (18%): " + gst);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill:" + finalBill);

        sc.close();
    }
        }
    }