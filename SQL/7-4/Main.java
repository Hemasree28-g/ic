public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(101, "Laptop", "Electronics", 50000, 10);

        Product p2 = new Product(102, "Mouse", "Electronics", 500, 3);

        Product p3 = new Product(103, "Keyboard", "Electronics", 1500, 8);

        Product p4 = new Product(104, "Monitor", "Electronics", 12000, 2);
        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);
        dao.addProduct(p4);
        dao.viewProducts();
        dao.searchProduct(102);
        Product p5 = new Product(101, "Laptop", "Electronics", 55000, 15);
        dao.updateProduct(p5);
        dao.deleteProduct(103);
        dao.displayLowStock();
    }
}