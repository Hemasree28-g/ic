package model;
public class Customer {
    private int customerId;
    private String customerName, phone, email, city;
    public Customer(int id,String name,String phone,String email,String city){
        this.customerId=id; this.customerName=name; this.phone=phone; this.email=email; this.city=city;
    }
    public int getCustomerId(){return customerId;}
    public String getCustomerName(){return customerName;}
    public String getPhone(){return phone;}
    public String getEmail(){return email;}
    public String getCity(){return city;}
}
