package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Order_Dish {
    private Long orderId;             // Foreign key reference to Inventory
    private Long dishId;                  // Foreign key reference to Dish
    private int quantityOrdered;             // Quantity of the inventory item used in the dish
    private String status;             //cancelled or something else 
}
