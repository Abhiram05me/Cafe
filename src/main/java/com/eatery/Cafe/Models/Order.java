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
public class Order {
    private Long orderId;              // Unique identifier for the order
    private Long chefId;           // Foreign key to Customer
    private Long waiterId;             // Foreign key to Waiter
    private LocalDate date;            // Date of the order
    private LocalTime time;            // Time of the order
    private String status;             // Current status of the order (e.g., Pending, Completed,Cancelled)
    private Long tableId; 
}



