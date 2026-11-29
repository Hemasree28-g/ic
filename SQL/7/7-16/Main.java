import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();
        HashMap<Integer, Double> priceMap = new HashMap<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "root"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {

                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("stock_quantity");

                Product p = new Product(id, name, price, quantity);

                products.add(p);
                priceMap.put(id, price);
            }

            System.out.println("All Products:");

            for (Product p : products) {
                p.display();
            }

            Scanner sc = new Scanner(System.in);

            System.out.println("\nEnter Product ID to search price:");
            int searchId = sc.nextInt();

            if (priceMap.containsKey(searchId)) {
                System.out.println("Product Price: " + priceMap.get(searchId));
            } else {
                System.out.println("Product not found");
            }

            System.out.println("\nProducts costing more than 5000:");

            for (Product p : products) {
                if (p.getPrice() > 5000) {
                    p.display();
                }
            }

            System.out.println("\nEnter Product ID to update price:");
            int updateId = sc.nextInt();

            System.out.println("Enter new price:");
            double newPrice = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE products SET price = ? WHERE product_id = ?"
            );

            ps.setDouble(1, newPrice);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Product p : products) {
                    if (p.getProductId() == updateId) {
                        p.setPrice(newPrice);
                        break;
                    }
                }

                priceMap.put(updateId, newPrice);

                System.out.println("Product price updated successfully");

            } else {
                System.out.println("Product not found");
            }

            System.out.println("\nFinal Product List:");

            for (Product p : products) {
                p.display();
            }

            System.out.println("\nUpdated HashMap:");
            System.out.println(priceMap);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}