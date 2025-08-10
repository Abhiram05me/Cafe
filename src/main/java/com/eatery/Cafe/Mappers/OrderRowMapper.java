package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import com.eatery.Cafe.Models.Order;


public class OrderRowMapper implements RowMapper<Order> {

    @Override
    public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
        Order order = new Order();
        
        // Mapping columns from the ResultSet to the Order object
        order.setOrderId(rs.getLong("orderid"));  
        order.setChefId(rs.getLong("chefid"));  
        order.setWaiterId(rs.getLong("waiterid"));  
        order.setDate(rs.getObject("date", LocalDate.class));  
        order.setTime(rs.getObject("time", LocalTime.class)); 
        order.setStatus(rs.getString("status"));  
        order.setTableId(rs.getLong("tableid"));  
        
        return order;
    }
}