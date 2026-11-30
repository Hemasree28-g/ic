package payment;
public class CashPayment extends Payment {
    @Override public void processPayment(double amount){System.out.println("Cash payment received: Rs."+amount);}
}
