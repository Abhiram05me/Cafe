package com.eatery.Cafe.Services;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Inventory;
import com.eatery.Cafe.Repositories.InventoryRepo;

@Service
public class InventoryService {
    
    @Autowired
    private InventoryRepo inventoryRepo;
    
    public List<Inventory> getAllInventories() {
        return inventoryRepo.findAllInventories();
    }

    public void updateInventoryQuantity(Long orderId) {
    List<Long> dishIds = inventoryRepo.getDishesByOrderId(orderId);

    for (Long dishId : dishIds) {
        List<Map<String, Object>> inventoryData = inventoryRepo.getInventoryDataByDishId(dishId);

        for (Map<String, Object> row : inventoryData) {
            Long inventoryId = (Long) row.get("inventoryid");
            int quantityUsed = (int) row.get("quantityused");

            // Directly use JdbcTemplate to update inventory
            inventoryRepo.updateInventoryQuantity(inventoryId, quantityUsed);
        }
    }
}
    
}
