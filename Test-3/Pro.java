abstract class Product {
int productId;
String productName;
double price;
Product(int productId, String productName, double price) {
this.productId = productId;
this.productName = productName;
this.price = price;
}
abstract double calculateDiscount();
}
class Electronics extends Product {
Electronics(int productId, String productName, double price) {
super(productId, productName, price);
}
@Override
double calculateDiscount() {
return price * 0.10; 
}
void displayDetails() {
double discount = calculateDiscount();
double finalPrice = price - discount;
System.out.println("Product ID : " + productId);
System.out.println("Product Name : " + productName);
System.out.println("Original Price : ₹" + price);
System.out.println("Discount (10%) : ₹" + discount);
System.out.println("Final Price : ₹" + finalPrice);
}
}
public class Pro{
public static void main(String[] args) {
Electronics e1 = new Electronics(101, "Laptop", 50000);
e1.displayDetails();
}
}