package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Owner {
    private Long ownerId; 
    private String name;
    private String city; 
    private String partnership;
    private String state; 
    private Long userId;
    private String phoneNo1; // First phone number
    private String phoneNo2;  
    private String email;   // Foreign key to User entity }
   
    }
   
