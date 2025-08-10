package com.eatery.Cafe.Repositories;

import com.eatery.Cafe.Models.Purchases;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PurchasesRepo{

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL to get all purchases
    public List<Purchases> getAllPurchases() {
        String sql = """
            SELECT p.purchaseId, p.amount, p.quantity, p.date, 
                   p.purchasedInventoryId, p.purchasedFrom, p.sanctionedBy, 
                   i.itemname AS inventoryName, s.name AS supplierName, o.name AS ownerName
            FROM purchases p
            LEFT JOIN inventory i ON p.purchasedInventoryId = i.inventoryId
            LEFT JOIN supplier s ON p.purchasedFrom = s.supplierId
            LEFT JOIN owner o ON p.sanctionedBy = o.ownerId
        """;
        return jdbcTemplate.query(sql, this::mapRowToPurchase);
    }

    // SQL to insert a new purchase
    public int savePurchase(Purchases purchase) {
        String sql = "INSERT INTO Purchases (amount, quantity, date, purchasedInventoryId, purchasedFrom, sanctionedBy) VALUES (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                purchase.getAmount(),
                purchase.getQuantity(),
                purchase.getDate(),
                purchase.getPurchasedInventoryId(),
                purchase.getPurchasedFrom(),
                purchase.getSanctionedBy());
    }

    // Helper method to map ResultSet to Purchases object
    private Purchases mapRowToPurchase(ResultSet rs, int rowNum) throws SQLException {
        return new Purchases(
                rs.getLong("purchaseId"),
                rs.getDouble("amount"),
                rs.getInt("quantity"),
                rs.getDate("date").toLocalDate(),
                rs.getLong("purchasedInventoryId"),
                rs.getLong("purchasedFrom"),
                rs.getLong("sanctionedBy"),
                rs.getString("inventoryName"),
                rs.getString("supplierName"),
                rs.getString("ownerName")
        );
    }

    // Method to add quantity to the inventory based on purchased inventory ID
    public int addQuantity(Long purchasedInventoryId, int quantity) {
        String sql = "UPDATE inventory SET quantity = quantity + ? WHERE inventoryId = ?";
        return jdbcTemplate.update(sql, quantity, purchasedInventoryId);
    }
}
