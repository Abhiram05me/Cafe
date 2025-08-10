package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component


public class Waiter {
    private Long waiterId;
    private String name;
    private String phoneNo;
    private double salary;
    private String accountNo;
    private Long userId; // Foreign key to User entity
    private String shift;            // The shift assigned to the waiter (e.g., morning, evening)
}
