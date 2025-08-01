package com.grocery.store.service;

import com.grocery.store.entity.Order;
import com.grocery.store.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order placeOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getCustomerOrderHistory(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
