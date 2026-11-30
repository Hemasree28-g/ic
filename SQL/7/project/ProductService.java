package service;
import dao.ProductDAO;
import model.Product;
import java.sql.SQLException;
import java.util.*;

public class ProductService {
    private final ProductDAO dao=new ProductDAO();
    private final List<Product> products=new ArrayList<>();
    private final Map<Integer,Product> productMap=new HashMap<>();
    private final Set<String> categories=new HashSet<>();
    private final Set<Double> sortedPrices=new TreeSet<>();
    private final Map<Integer,Integer> stockMap=new TreeMap<>();

    public void refresh() throws SQLException {
        products.clear(); productMap.clear(); categories.clear(); sortedPrices.clear(); stockMap.clear();
        products.addAll(dao.findAll());
        for(Product p:products){productMap.put(p.getProductId(),p); categories.add(p.getCategory()); sortedPrices.add(p.getPrice()); stockMap.put(p.getProductId(),p.getStockQuantity());}
    }
    public void add(Product p) throws SQLException {dao.add(p); refresh();}
    public Product search(int id) throws SQLException {refresh(); return productMap.get(id);}
    public List<Product> all() throws SQLException {refresh(); return new ArrayList<>(products);}
    public Set<String> categories() throws SQLException {refresh(); return new TreeSet<>(categories);}
    public Set<Double> prices() throws SQLException {refresh(); return new TreeSet<>(sortedPrices);}
    public Map<Integer,Integer> stock() throws SQLException {refresh(); return new TreeMap<>(stockMap);}
    public boolean updatePrice(int id,double price) throws SQLException {if(price<=0) throw new IllegalArgumentException("Price must be positive"); boolean ok=dao.updatePrice(id,price); refresh(); return ok;}
    public boolean updateStock(int id,int qty) throws SQLException {if(qty<0) throw new IllegalArgumentException("Stock cannot be negative"); boolean ok=dao.updateStock(id,qty); refresh(); return ok;}
    public boolean delete(int id) throws SQLException {boolean ok=dao.delete(id); refresh(); return ok;}
}
