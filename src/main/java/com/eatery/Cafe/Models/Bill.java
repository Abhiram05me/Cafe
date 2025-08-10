package com.eatery.Cafe.Models;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Bill {
    private Long orderId;              // Primary key and foreign key to Order
    private LocalDate date;            // Date when the bill was generated
    private LocalTime time;            // Time when the bill was generated
    private double totalAmount;        // Total amount of the bill
    private String paymentMethod;      // Payment method used (e.g., Cash, Credit Card)
    private boolean isPaid;            // Indicates if the bill has been paid (true/false)

    // Constructors, getters, and setters
}