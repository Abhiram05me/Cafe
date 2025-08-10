package com.eatery.Cafe.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class BasketDTO {
    private Long dishId;                  // Foreign key reference to Dish
    private int quantityOrdered;
}
