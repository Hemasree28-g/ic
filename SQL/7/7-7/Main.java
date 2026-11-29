class Main {

    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        Customer c1 = new Customer(
            101, "Ravi", "ravi@gmail.com", "Hyderabad"
        );

        Customer c2 = new Customer(
            102, "Priya", "priya@gmail.com", "Chennai"
        );

        Product p1 = new Product(
            201, "Laptop", 50000, 10
        );

        Product p2 = new Product(
            202, "Mobile", 20000, 15
        );

        System.out.println("===== ADD CUSTOMERS =====");

        dao.addCustomer(c1);
        dao.addCustomer(c2);

        System.out.println("\n===== ADD PRODUCTS =====");

        dao.addProduct(p1);
        dao.addProduct(p2);
        Order o1 = new Order(301, c1, p1, 2);

        Order o2 = new Order(302, c2, p2, 1);

        Order o3 = new Order(303, c1, p2, 3);

        System.out.println("\n===== CREATE ORDERS =====");

        dao.addOrder(o1);
        dao.addOrder(o2);
        dao.addOrder(o3);

        System.out.println("\n===== ORDER DETAILS =====");

        dao.displayOrders();
    }
}