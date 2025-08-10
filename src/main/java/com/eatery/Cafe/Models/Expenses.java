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
public class Expenses {
     private Long expenseId;
    private String type;             // Type of expense (e.g., food, utilities, salary)
    private LocalDate date;             // Date of the expense
    private double amount;           // Amount of the expense
    private String description;      // Brief description of the expense
    private String paymentMethod;    // Payment method (e.g., cash, credit card, bank transfer)

}
