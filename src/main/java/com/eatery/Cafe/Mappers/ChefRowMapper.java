package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;

import com.eatery.Cafe.Models.Chef;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ChefRowMapper implements RowMapper<Chef> {
    @Override
    public Chef mapRow(ResultSet rs, int rowNum) throws SQLException {
        Chef chef = new Chef();
        chef.setChefId(rs.getLong("chefId"));
        chef.setName(rs.getString("name"));
        chef.setSalary(rs.getDouble("salary"));
        chef.setAccountNo(rs.getString("accountNo"));
        chef.setStreetAddress(rs.getString("streetAddress"));
        chef.setCity(rs.getString("city"));
        chef.setUserId(rs.getLong("userId")); // Assuming userId is stored as Long
        chef.setEmail(rs.getString("chefEmail"));
        return chef;
    }
}
