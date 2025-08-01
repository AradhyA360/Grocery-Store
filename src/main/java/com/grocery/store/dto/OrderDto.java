package com.grocery.store.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private Long customerId;
    private String customerName;
    private Long productId;
    private double amount;
}
