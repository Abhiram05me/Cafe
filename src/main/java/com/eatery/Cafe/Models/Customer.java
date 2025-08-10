package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Customer {
    private Long customerId;
    private String firstName;
    private String lastName;
    private String city;               // Second part of the address
    private String phoneNo;
    private Long userId;             // Foreign key to Waiter
    private String email;             // Customer's email address
}
