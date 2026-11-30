import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO {

    // Insert Product
    public void addProduct(int id, String name,
                           String category,
                           double price,
                           int stock) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO products VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, stock);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Display Products
    public void displayProducts() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- PRODUCT LIST -----");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("product_name") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getInt("stock_quantity"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Product Price
    public void updateProductPrice(int id,
                                   double newPrice) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE products SET price=? WHERE product_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setDouble(1, newPrice);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Price Updated Successfully");
            else
                System.out.println("Product Not Found");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Delete Product
    public void deleteProduct(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Deleted Successfully");
            else
                System.out.println("Product Not Found");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}