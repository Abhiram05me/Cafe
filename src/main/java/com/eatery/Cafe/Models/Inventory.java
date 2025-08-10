package com.eatery.Cafe.Models;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Inventory {
    private Long inventoryId;            // Unique identifier for the inventory item
    private String itemName;       // Name of the ingredient or item in the inventory
    private int quantity;                // Quantity of the ingredient or item available
    private String unitOfMeasure;        // Unit of measurement (e.g., kg, liters, pieces)
    private LocalDate dateOfExpiry;     // Date when the item expires
    private String category;             // Category of the item (e.g., dairy, vegetables, meat)
}
