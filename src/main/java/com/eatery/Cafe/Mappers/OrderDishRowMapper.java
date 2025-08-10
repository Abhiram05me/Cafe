package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.eatery.Cafe.Models.Order_Dish;

public class OrderDishRowMapper implements RowMapper<Order_Dish> {

    @Override
    public Order_Dish mapRow(ResultSet rs, int rowNum) throws SQLException {
        Order_Dish orderDish = new Order_Dish();
        
        // Mapping columns from the ResultSet to the Order_Dish object
        orderDish.setOrderId(rs.getLong("orderId"));  // Assuming your DB column is orderId
        orderDish.setDishId(rs.getLong("dishId"));    // Assuming your DB column is dishId
        orderDish.setQuantityOrdered(rs.getInt("quantityOrdered"));  // Assuming your DB column is quantityOrdered
        orderDish.setStatus(rs.getString("status"));  // Assuming your DB column is status
        
        return orderDish;
    }
}
