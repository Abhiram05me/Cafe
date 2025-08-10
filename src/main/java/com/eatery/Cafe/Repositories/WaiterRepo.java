package com.eatery.Cafe.Repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.eatery.Cafe.Models.Waiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class WaiterRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Method to find a Waiter by user ID
    public Waiter findByUserId(Long userId) {
        String sql = "SELECT * FROM Waiter WHERE userId = ?";
        
        try {
            return jdbcTemplate.queryForObject(sql, this::mapRowToWaiter, userId);
        } catch (EmptyResultDataAccessException e) {
            return null; // Or handle the case as per your requirement
        }
    }


    // Helper method to map ResultSet to Waiter object
    private Waiter mapRowToWaiter(ResultSet rs, int rowNum) throws SQLException {
        Waiter waiter = new Waiter();
        waiter.setWaiterId(rs.getLong("waiterId"));
        waiter.setName(rs.getString("name"));
        waiter.setSalary(rs.getDouble("salary"));
        waiter.setAccountNo(rs.getString("accountNo"));
        waiter.setUserId(rs.getLong("userId"));
        waiter.setShift(rs.getString("shift"));
        return waiter;
    }
    
    // Other existing methods...
}
