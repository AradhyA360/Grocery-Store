package com.grocery.store.controller;

import com.grocery.store.entity.Customer;
import com.grocery.store.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PutMapping("/update/{id}")
    public String updateCustomer(@PathVariable Long id, @Valid @RequestBody Customer updated) {
        try {
            service.updateCustomer(id, updated);
            return "Customer updated successfully!";
        } catch (Exception e) {
            return "Update failed: " + e.getMessage();
        }
    }

    @GetMapping("/profile")
    public Customer getProfile(Principal principal) {
        return service.findByEmail(principal.getName()).orElseThrow();
    }

    @GetMapping("/search")
    public List<Customer> searchCustomer(@RequestParam String name) {
        return service.searchByName(name);
    }
}
