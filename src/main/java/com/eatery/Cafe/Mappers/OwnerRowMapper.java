package com.eatery.Cafe.Mappers;

import com.eatery.Cafe.Models.Owner;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OwnerRowMapper implements RowMapper<Owner> {
    @Override
    public Owner mapRow(ResultSet rs, int rowNum) throws SQLException {
        Owner owner = new Owner();
        owner.setOwnerId(rs.getLong("ownerId"));
        owner.setName(rs.getString("name"));
        owner.setCity(rs.getString("city"));
        owner.setPartnership(rs.getString("partnership"));
        owner.setState(rs.getString("state"));
        owner.setUserId(rs.getLong("userId"));
        owner.setEmail(rs.getString("owneremail"));
        return owner;
    }
}
