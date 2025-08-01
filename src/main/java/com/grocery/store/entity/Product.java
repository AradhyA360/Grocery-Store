package com.grocery.store.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Positive(message = "Price must be a positive number")
    private double price;

    @Min(value = 0, message = "Quantity must be non-negative")
    private int quantity;

    private Long reservedCustomerId; // null if not reserved
}
