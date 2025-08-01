package com.grocery.store.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    private Long id;

    @NotBlank
    private String fullName;

    @Email
    private String email;

    @Pattern(
      regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).{8,}$",
      message = "Password must contain upper, lower, special char, min 8 chars"
    )
    private String password;

    @NotBlank
    private String address;

    @Pattern(regexp = "^\\d{10}$", message = "Phone must be 10 digits")
    private String phone;
}
