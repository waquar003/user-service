package com.learn.userservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "users")
@Getter
@Setter
class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must be at most 50 chars")
    @Column(nullable = false, length = 50)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email format")
    @Size(max = 50, message = "Email must be at most 50 chars")
    @Column(nullable = false, unique = true,  length = 50)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,14}$", message = "Phone must be 10-14 digits")
    @Column(nullable = false, unique = true, length = 14)
    private String phone;

    @PositiveOrZero(message = "Credit Score cannot be negative")
    private Integer creditScore;

    @PositiveOrZero(message = "Annual Income cannot be negative")
    private BigDecimal annualIncome;

    @PositiveOrZero(message = "Total Assets cannot be negative")
    private BigDecimal totalAssets;
}
