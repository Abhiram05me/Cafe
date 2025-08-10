package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.eatery.Cafe.Models.Supplier_phone;

public class SupplierPhoneRowMapper implements RowMapper<Supplier_phone> {

    @Override
    public Supplier_phone mapRow(ResultSet rs, int rowNum) throws SQLException {
        Supplier_phone supplierPhone = new Supplier_phone();
        supplierPhone.setSupplierId(rs.getLong("supplierId"));
        supplierPhone.setPhoneNumber(rs.getString("phoneNumber"));
        return supplierPhone;
    }
}

