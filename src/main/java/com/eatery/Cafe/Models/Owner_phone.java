package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Owner_phone { 
    private Long ownerId; // Foreign key to Owner entity 
    private String ownerPhone; // Renamed for clarity }
}    
