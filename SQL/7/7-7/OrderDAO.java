import java.sql.*;

class OrderDAO {
    void addCustomer(Customer c) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO customers VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getCity());

            ps.executeUpdate();

            System.out.println("Customer Added Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void addProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO products VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());

            ps.executeUpdate();

            System.out.println("Product Added Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void addOrder(Order o) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getCustomer().getCustomerId());
            ps.setInt(3, o.getProduct().getProductId());
            ps.setInt(4, o.getQuantity());
            ps.setDouble(5, o.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Order Created Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void displayOrders() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT c.customerName, p.productName, " +
                "o.quantity, o.totalAmount " +
                "FROM orders o " +
                "JOIN customers c ON o.customerId = c.customerId " +
                "JOIN products p ON o.productId = p.productId";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Customer Name: " + rs.getString("customerName"));

                System.out.println("Product Name: " + rs.getString("productName"));

                System.out.println("Quantity: " + rs.getInt("quantity"));

                System.out.println("Total Amount: " + rs.getDouble("totalAmount"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}