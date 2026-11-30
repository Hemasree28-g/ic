package payment;
public class UpiPayment extends Payment {
    @Override public void processPayment(double amount){System.out.println("UPI payment successful: Rs."+amount);}
}
