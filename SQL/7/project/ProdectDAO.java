package dao;
import model.Product;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class ProductDAO {
    public void add(Product p) throws SQLException {
        String q="INSERT INTO products(product_id,product_name,category,price,stock_quantity,supplier) VALUES(?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(q)){
            ps.setInt(1,p.getProductId()); ps.setString(2,p.getProductName()); ps.setString(3,p.getCategory());
            ps.setDouble(4,p.getPrice()); ps.setInt(5,p.getStockQuantity()); ps.setString(6,p.getSupplier()); ps.executeUpdate();
        }
    }
    public List<Product> findAll() throws SQLException {
        List<Product> list=new ArrayList<>();
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement("SELECT * FROM products ORDER BY product_id"); ResultSet rs=ps.executeQuery()){
            while(rs.next()) list.add(map(rs));
        } return list;
    }
    public Product findById(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement("SELECT * FROM products WHERE product_id=?")){
            ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()){if(rs.next()) return map(rs);}
        } return null;
    }
    public boolean updatePrice(int id,double price) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement("UPDATE products SET price=? WHERE product_id=?")){
            ps.setDouble(1,price); ps.setInt(2,id); return ps.executeUpdate()>0;
        }
    }
    public boolean updateStock(int id,int stock) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement("UPDATE products SET stock_quantity=? WHERE product_id=?")){
            ps.setInt(1,stock); ps.setInt(2,id); return ps.executeUpdate()>0;
        }
    }
    public boolean delete(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement("DELETE FROM products WHERE product_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }
    }
    private Product map(ResultSet rs) throws SQLException {
        return new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getString("category"),
            rs.getDouble("price"),rs.getInt("stock_quantity"),rs.getString("supplier"));
    }
}
