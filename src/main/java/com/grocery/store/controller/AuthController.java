package com.grocery.store.controller;

import com.grocery.store.entity.Customer;
import com.grocery.store.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String registerCustomer(@Valid @RequestBody Customer customer) {
        try {
            customer.setPassword(passwordEncoder.encode(customer.getPassword()));
            customerService.registerCustomer(customer);
            return "Customer registered successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
