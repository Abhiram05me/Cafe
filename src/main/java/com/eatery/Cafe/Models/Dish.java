package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Dish {
    private Long dishId;
    private String name;
    private String type; // This could represent the type of dish (e.g., starter, main course, etc.)
    private double price;
    private String category; // Add the category attribute
}
