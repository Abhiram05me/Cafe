package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Chef{
    private Long chefId;
    private String name;
    private double salary;
    private String accountNo;
    private String streetAddress; // First part of the address
    private String city;          // Second part of the address
    private String email;
    private Long userId;
    private String phoneNo1; // First phone number
    private String phoneNo2; // Second phone number
}
