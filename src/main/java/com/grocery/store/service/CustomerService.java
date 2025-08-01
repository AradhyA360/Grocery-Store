package com.grocery.store.service;

import com.grocery.store.entity.Customer;
import com.grocery.store.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public Customer registerCustomer(@Valid Customer customer) throws Exception {
        if (repository.findByEmail(customer.getEmail()).isPresent()) {
            throw new Exception("Email already exists");
        }
        customer.setRole("USER");
        return repository.save(customer);
    }

    public Customer updateCustomer(Long id, @Valid Customer updated) throws Exception {
        Customer existing = repository.findById(id).orElseThrow(() -> new Exception("Customer not found"));
        if (!existing.getEmail().equals(updated.getEmail()) &&
                repository.findByEmail(updated.getEmail()).isPresent()) {
            throw new Exception("Email already in use");
        }
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPassword(updated.getPassword());
        existing.setAddress(updated.getAddress());
        existing.setPhone(updated.getPhone());
        return repository.save(existing);
    }

    public List<Customer> searchByName(String name) {
        return repository.findByFullNameContainingIgnoreCase(name);
    }

    public Optional<Customer> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<Customer> findByEmail(String email) {
        return repository.findByEmail(email);
    }
}
