package com.eatery.Cafe.Models;


import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class Chef_Dish {
    private Long chefId;                 // Foreign key reference to Chef
    private Long dishId;                 // Foreign key reference to Dish
    private String feedback;              // Feedback from customers about the dish prepared by the chef
    private int rating;                   // Rating for the dish based on customer feedback (e.g., 1-5 scale)
}
