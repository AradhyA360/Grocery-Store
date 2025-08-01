package com.grocery.store.controller;

import com.grocery.store.entity.Product;
import com.grocery.store.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/admin/product")
    public Product registerProduct(@Valid @RequestBody Product product) {
        return productService.registerProduct(product);
    }

    @PutMapping("/admin/product/{id}")
    public Product updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) throws Exception {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/admin/product/{id}")
    public String deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return "Product deleted successfully.";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @GetMapping("/user/products")
    public List<Product> searchProduct(@RequestParam String name) {
        List<Product> results = productService.searchByName(name);
        if (results.isEmpty()) throw new RuntimeException("Product not found");
        return results;
    }

    @GetMapping("/user/products/all")
    public List<Product> getAllProducts() {
        return productService.getAll();
    }
}
