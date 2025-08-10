package com.eatery.Cafe.Models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

public class Supplier {
    private Long supplierId;
    private String name;
    private String city;
    private String state;
}
