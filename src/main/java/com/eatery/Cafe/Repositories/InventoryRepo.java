package com.eatery.Cafe.Repositories;

import com.eatery.Cafe.Models.Inventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Repository
public class InventoryRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL query to retrieve all inventory records
    public List<Inventory> findAllInventories() {
        String sql = "SELECT * FROM Inventory";
        return jdbcTemplate.query(sql, this::mapRowToInventory);
    }

    // Maps each row of ResultSet to an Inventory object
    private Inventory mapRowToInventory(ResultSet rs, int rowNum) throws SQLException {
        Inventory inventory = new Inventory();
        inventory.setInventoryId(rs.getLong("inventoryId"));
        inventory.setItemName(rs.getString("itemname"));
        // Add additional fields as needed
        return inventory;
    }

    // In getDishesByOrderId method, replace the deprecated usage
    public List<Long> getDishesByOrderId(Long orderId) {
        String query = "SELECT dishid FROM OrderDish WHERE orderid = ?";
        return jdbcTemplate.query(query, (rs, rowNum) -> rs.getLong("dishid"), orderId);
    }

    // Retrieves the inventory ID and quantity used for a given dish ID from the InventoryDish table
    public List<Map<String, Object>> getInventoryDataByDishId(Long dishId) {
        String query = "SELECT inventoryid, quantityused FROM InventoryDish WHERE dishid = ?";
        return jdbcTemplate.queryForList(query, dishId);
    }

    // Directly updates inventory quantity
    public void updateInventoryQuantity(Long inventoryId, int quantityUsed) {
        String query = "UPDATE Inventory SET quantity = quantity - ? WHERE inventoryid = ?";
        jdbcTemplate.update(query, quantityUsed, inventoryId);
    }
}
