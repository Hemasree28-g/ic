class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;

    Product(int productId, String productName,
            String category, double price) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }

    // Getters

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Display Product Details

    public void displayProduct() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("-------------------------");
    }
}