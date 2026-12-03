package com.example.products.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.products.DAO.ProductDAO;
import com.example.products.model.ProductEntity;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    // Add Product
    public ProductEntity addProduct(ProductEntity product) {

        if (product.getPrice() <= 0) {
            throw new RuntimeException("Price must be greater than zero");
        }

        if (product.getQuantity() < 0) {
            throw new RuntimeException("Quantity cannot be negative");
        }

        // Automatically update availability based on quantity
        product.setAvailability(product.getQuantity() > 0);

        return dao.saveProduct(product);
    }

    // Get All Products
    public List<ProductEntity> getAllProducts() {
        return dao.getAllProducts();
    }

    // Get Product By ID
    public ProductEntity getProductById(int id) {
        return dao.getProductById(id);
    }

    // Update Product
    public ProductEntity updateProduct(int id, ProductEntity product) {

        ProductEntity oldData = dao.getProductById(id);

        if (oldData == null) {
            return null;
        }

        if (product.getPrice() <= 0) {
            throw new RuntimeException("Price must be greater than zero");
        }

        if (product.getQuantity() < 0) {
            throw new RuntimeException("Quantity cannot be negative");
        }

        oldData.setProductName(product.getProductName());
        oldData.setCategory(product.getCategory());
        oldData.setBrand(product.getBrand());
        oldData.setPrice(product.getPrice());
        oldData.setQuantity(product.getQuantity());
        oldData.setSupplierName(product.getSupplierName());

        oldData.setAvailability(product.getQuantity() > 0);

        return dao.updateProduct(oldData);
    }

    // Delete Product
    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

    // Search By Category
    public List<ProductEntity> getProductsByCategory(String category) {
        return dao.getProductsByCategory(category);
    }

    // Search By Brand
    public List<ProductEntity> getProductsByBrand(String brand) {
        return dao.getProductsByBrand(brand);
    }

    // Search Low Stock Products
    public List<ProductEntity> getLowStockProducts(int quantity) {
        return dao.getLowStockProducts(quantity);
    }

    // Get Available Products
    public List<ProductEntity> getAvailableProducts() {
        return dao.getAvailableProducts();
    }
}