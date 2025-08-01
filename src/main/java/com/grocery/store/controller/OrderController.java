package com.grocery.store.controller;

import com.grocery.store.entity.Order;
import com.grocery.store.entity.Customer;
import com.grocery.store.service.CustomerService;
import com.grocery.store.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/order")
    public String placeOrder(@RequestBody Order order, Principal principal) {
        Customer customer = customerService.findByEmail(principal.getName()).orElseThrow();
        order.setCustomerId(customer.getId());
        order.setCustomerName(customer.getFullName());
        orderService.placeOrder(order);
        return "Order placed successfully!";
    }

    @GetMapping("/order/history")
    public List<Order> getOrderHistory(Principal principal) {
        Customer customer = customerService.findByEmail(principal.getName()).orElseThrow();
        return orderService.getCustomerOrderHistory(customer.getId());
    }
}
