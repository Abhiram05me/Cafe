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

public class Purchases {
    private Long purchaseId;            // Unique identifier for the purchase
    private double amount;              // Total amount for the purchase
    private int quantity;               // Quantity of items purchased
    private LocalDate date;                // Date of the purchase
    private Long purchasedInventoryId;  // Foreign key to Inventory
    private Long purchasedFrom;         // Foreign key to Supplier (who the items were purchased from)
    private Long sanctionedBy;          // Foreign key to Owner (who sanctioned the purchase)
    // private Long expenseId;             // Foreign key to Expenses (related expense)
    private String inventoryName;
    private String supplierName;
    private String ownerName;
}
