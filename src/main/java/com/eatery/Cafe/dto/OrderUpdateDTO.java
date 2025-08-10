package com.eatery.Cafe.dto;

import java.util.Map;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class OrderUpdateDTO {
    private Long orderId;
    private Long tableId;
    private Map<Long, Integer> dishQuantities; // Map of dishId to quantity
    private Map<Long, String> dishStatuses;
    
    public OrderUpdateDTO(Long orderId, Long tableId, Map<Long, Integer> dishQuantities) {
        this.orderId = orderId;
        this.tableId = tableId;
        this.dishQuantities = dishQuantities;
    } 
}
