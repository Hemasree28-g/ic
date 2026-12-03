package com.example.products.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.products.Service.ProductService;
import com.example.products.model.ProductEntity;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Add Product
    @PostMapping
    public ProductEntity addProduct(@RequestBody ProductEntity product) {
        return service.addProduct(product);
    }

    // Get All Products
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductEntity> getProductById(@PathVariable int id) {

        ProductEntity product = service.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity> updateProduct(
            @PathVariable int id,
            @RequestBody ProductEntity product) {

        ProductEntity updatedProduct = service.updateProduct(id, product);

        if (updatedProduct == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProduct);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {

        if (service.getProductById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        service.deleteProduct(id);

        return ResponseEntity.ok("Product deleted successfully");
    }

    // Search By Category
    @GetMapping("/category/{category}")
    public List<ProductEntity> getProductsByCategory(
            @PathVariable String category) {
        return service.getProductsByCategory(category);
    }

    // Search By Brand
    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getProductsByBrand(
            @PathVariable String brand) {
        return service.getProductsByBrand(brand);
    }

    // Get Low Stock Products
    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStockProducts(
            @PathVariable int quantity) {
        return service.getLowStockProducts(quantity);
    }

    // Get Available Products
    @GetMapping("/available")
    public List<ProductEntity> getAvailableProducts() {
        return service.getAvailableProducts();
    }
}