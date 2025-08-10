package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Inventory_Dish {
    private Long inventoryId;             // Foreign key reference to Inventory
    private Long dishId;                  // Foreign key reference to Dish
    private int quantityUsed;             // Quantity of the inventory item used in the dish

}
