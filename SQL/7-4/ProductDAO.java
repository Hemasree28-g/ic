import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO implements ProductOperations {

    // 1. Add Product
    @Override
    public void addProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }


    // 2. View All Products
    @Override
    public void viewProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== PRODUCT DETAILS ==========");

            while (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("productId"));

                System.out.println("Product Name: " + rs.getString("productName"));

                System.out.println("Category: " + rs.getString("category"));

                System.out.println("Price: " + rs.getDouble("price"));

                System.out.println("Stock Quantity: " + rs.getInt("stockQuantity"));

                System.out.println("--------------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }


    // 3. Search Product Using ID
    @Override
    public void searchProduct(int productId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nProduct Found");

                System.out.println("Product ID: " + rs.getInt("productId"));

                System.out.println("Product Name: " + rs.getString("productName"));

                System.out.println("Category: " + rs.getString("category"));

                System.out.println("Price: " + rs.getDouble("price"));

                System.out.println("Stock Quantity: " + rs.getInt("stockQuantity"));

            } else {

                System.out.println("Product Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }


    // 4. Update Product
    @Override
    public void updateProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE products SET productName = ?, category = ?, price = ?, stockQuantity = ? WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Updated Successfully");

            } else {

                System.out.println("Product Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }


    // 5. Delete Product
    @Override
    public void deleteProduct(int productId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM products WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Deleted Successfully");

            } else {

                System.out.println("Product Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }


    // 6. Display Low Stock Products
    @Override
    public void displayLowStock() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE stockQuantity < 5";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== LOW STOCK PRODUCTS ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID: " + rs.getInt("productId"));

                System.out.println("Product Name: " + rs.getString("productName"));

                System.out.println("Category: " + rs.getString("category"));

                System.out.println("Price: " + rs.getDouble("price"));

                System.out.println("Stock Quantity: " + rs.getInt("stockQuantity"));

                System.out.println("--------------------------------");
            }

            if (!found) {
                System.out.println("No Low Stock Products Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}