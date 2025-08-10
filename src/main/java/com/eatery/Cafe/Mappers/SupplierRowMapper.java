package com.eatery.Cafe.Mappers;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import com.eatery.Cafe.Models.Supplier;

public class SupplierRowMapper implements RowMapper<Supplier> {
    @Override
    public Supplier mapRow(ResultSet rs, int rowNum) throws SQLException {
        Supplier supplier = new Supplier();
        supplier.setSupplierId(rs.getLong("supplierId"));
        supplier.setName(rs.getString("name"));
        supplier.setCity(rs.getString("city"));
        supplier.setState(rs.getString("state"));
        return supplier;
    }
}
