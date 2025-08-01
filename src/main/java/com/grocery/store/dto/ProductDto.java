package com.grocery.store.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private Long id;

    @NotBlank
    private String name;

    @Positive
    private double price;

    @Min(0)
    private int quantity;
}
