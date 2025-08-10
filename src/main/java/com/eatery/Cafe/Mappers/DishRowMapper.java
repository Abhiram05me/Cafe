package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.eatery.Cafe.Models.Dish;

public class DishRowMapper implements RowMapper<Dish> {
    @Override
    public Dish mapRow(ResultSet rs, int rowNum) throws SQLException {
        Dish dish = new Dish();
        dish.setDishId(rs.getLong("dishid")); // Map dish_id
        dish.setName(rs.getString("name"));    // Map name
        dish.setType(rs.getString("type"));    // Map type
        dish.setPrice(rs.getDouble("price"));  // Map price
        dish.setCategory(rs.getString("category")); // Map category
        return dish;
    }
}
