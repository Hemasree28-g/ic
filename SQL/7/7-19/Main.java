import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        LinkedList<Order> pendingOrders = new LinkedList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "root"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM orders");

            while (rs.next()) {

                Order o = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(o.getOrderId(), o);

                if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
                    pendingOrders.add(o);
                }
            }

            System.out.println("All Orders:");

            for (Order o : orders.values()) {
                o.display();
            }

            System.out.println("\nPending Orders:");

            for (Order o : pendingOrders) {
                o.display();
            }

            if (!pendingOrders.isEmpty()) {

                Order processedOrder = pendingOrders.removeFirst();

                processedOrder.setOrderStatus("Completed");

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE orders SET order_status = ? WHERE order_id = ?"
                );

                ps.setString(1, "Completed");
                ps.setInt(2, processedOrder.getOrderId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("\nOrder processed successfully:");
                    processedOrder.display();
                } else {
                    System.out.println("Database update failed");
                    pendingOrders.addFirst(processedOrder);
                }

            } else {
                System.out.println("\nNo pending orders available");
            }

            System.out.println("\nRemaining Pending Orders:");

            for (Order o : pendingOrders) {
                o.display();
            }

            System.out.println("\nFinal All Orders:");

            for (Order o : orders.values()) {
                o.display();
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}