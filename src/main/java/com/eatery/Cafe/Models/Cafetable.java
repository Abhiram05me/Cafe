package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Cafetable {
    private Long tableId;
    private String status;        // Current status of the table (e.g., "Occupied", "Available")
    private int capacity;         // Number of seats
}
