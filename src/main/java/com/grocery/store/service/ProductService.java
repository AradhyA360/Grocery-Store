package com.grocery.store.service;

import com.grocery.store.entity.Product;
import com.grocery.store.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product registerProduct(@Valid Product product) {
        return repository.save(product);
    }

    public Product updateProduct(Long id, @Valid Product updatedProduct) throws Exception {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));
        existing.setName(updatedProduct.getName());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setReservedCustomerId(updatedProduct.getReservedCustomerId());
        return repository.save(existing);
    }

    public void deleteProduct(Long id) throws Exception {
        if (!repository.existsById(id)) {
            throw new Exception("Product not found");
        }
        repository.deleteById(id);
    }

    public List<Product> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }
}
