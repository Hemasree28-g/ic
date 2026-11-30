public class CardPayment extends Payment {
    @Override public void processPayment(double amount){System.out.println("Card payment successful: Rs."+amount);}
}
