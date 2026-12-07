import java.util.ArrayList;

// MenuItem Class
class MenuItem {

    private int itemId;
    private String itemName;
    private double price;

    // Constructor
    MenuItem(int itemId, String itemName, double price) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    // Getters
    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    // Display Menu Item
    void displayMenuItem() {

        System.out.println(
            itemId + " | " + itemName + " | Rs." + price
        );
    }
}


// Customer Class
class Customer {

    private int customerId;
    private String customerName;
    private String phoneNumber;

    // Constructor
    Customer(int customerId, String customerName, String phoneNumber) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Display Customer Details
    void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone Number: " + phoneNumber);
    }
}


// Order Class
class Order {

    private int orderId;
    private Customer customer;

    private ArrayList<MenuItem> orderItems;

    // Constructor
    Order(int orderId, Customer customer) {

        this.orderId = orderId;
        this.customer = customer;

        orderItems = new ArrayList<>();
    }

    // Add Items to Order
    void addItem(MenuItem item) {

        orderItems.add(item);

        System.out.println(item.getItemName() + " added to order.");
    }

    // Calculate Subtotal
    double calculateTotal() {

        double total = 0;

        for (MenuItem item : orderItems) {

            total = total + item.getPrice();
        }

        return total;
    }

    // Apply Discount
    double calculateDiscount() {

        double total = calculateTotal();

        if (total >= 1000) {

            return total * 0.10;

        } else if (total >= 500) {

            return total * 0.05;
        }

        return 0;
    }

    // Calculate Final Bill
    double calculateFinalBill() {

        return calculateTotal() - calculateDiscount();
    }

    // Display Order Details
    void displayOrder() {

        System.out.println("\n========== ORDER BILL ==========");

        System.out.println("Order ID: " + orderId);

        customer.displayCustomer();

        System.out.println("\nOrdered Items:");

        for (MenuItem item : orderItems) {

            System.out.println(
                item.getItemName() + " - Rs." + item.getPrice()
            );
        }

        System.out.println("--------------------------------");

        System.out.println("Total Amount: Rs." + calculateTotal());

        System.out.println("Discount: Rs." + calculateDiscount());

        System.out.println("Final Bill: Rs." + calculateFinalBill());

        System.out.println("================================");
    }
}


// Restaurant Class
class Restaurant {

    private String restaurantName;

    private ArrayList<MenuItem> menuItems;

    private ArrayList<Order> orders;

    // Constructor
    Restaurant(String restaurantName) {

        this.restaurantName = restaurantName;

        menuItems = new ArrayList<>();

        orders = new ArrayList<>();
    }

    // Add Menu Item
    void addMenuItem(MenuItem item) {

        menuItems.add(item);

        System.out.println(item.getItemName() + " added to menu.");
    }

    // Display Menu
    void displayMenu() {

        System.out.println("\n===== " + restaurantName + " MENU =====");

        for (MenuItem item : menuItems) {

            item.displayMenuItem();
        }
    }

    // Place Order
    Order placeOrder(int orderId, Customer customer) {

        Order order = new Order(orderId, customer);

        orders.add(order);

        System.out.println("\nOrder placed successfully!");

        return order;
    }

    // Display All Orders
    void displayAllOrders() {

        System.out.println("\n===== ALL RESTAURANT ORDERS =====");

        for (Order order : orders) {

            order.displayOrder();
        }
    }
}

public class Order {

    public static void main(String[] args) {

        // Create Restaurant
        Restaurant restaurant = new Restaurant("Food Paradise");

        // Create Menu Items
        MenuItem m1 = new MenuItem(101, "Pizza", 400);

        MenuItem m2 = new MenuItem(102, "Burger", 200);

        MenuItem m3 = new MenuItem(103, "Biryani", 300);

        MenuItem m4 = new MenuItem(104, "Ice Cream", 150);

        MenuItem m5 = new MenuItem(105, "Pasta", 250);

        // Add Items to Restaurant Menu
        restaurant.addMenuItem(m1);
        restaurant.addMenuItem(m2);
        restaurant.addMenuItem(m3);
        restaurant.addMenuItem(m4);
        restaurant.addMenuItem(m5);

        // Display Restaurant Menu
        restaurant.displayMenu();

        // Create Customers
        Customer c1 = new Customer(1, "Hema", "9876543210");

        Customer c2 = new Customer(2, "Ravi", "9876501234");

        // Customer 1 Places Order
        System.out.println("\n===== CUSTOMER 1 ORDER =====");

        Order order1 = restaurant.placeOrder(501, c1);

        order1.addItem(m1);
        order1.addItem(m2);
        order1.addItem(m3);
        order1.addItem(m4);

        // Display Customer 1 Bill
        order1.displayOrder();

        // Customer 2 Places Order
        System.out.println("\n===== CUSTOMER 2 ORDER =====");

        Order order2 = restaurant.placeOrder(502, c2);

        order2.addItem(m2);
        order2.addItem(m4);

        // Display Customer 2 Bill
        order2.displayOrder();

        // Display All Orders
        restaurant.displayAllOrders();
    }
}