package com.grocery.store.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @Email
    private String email;

    @NotBlank
    private String fullName;

    @Pattern(
      regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).{8,}$",
      message = "Password must be at least 8 characters with upper, lower, and special characters"
    )
    private String password;

    @NotBlank
    private String address;

    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be 10 digits")
    private String phone;

    private String role; // "USER" or "ADMIN"
}
