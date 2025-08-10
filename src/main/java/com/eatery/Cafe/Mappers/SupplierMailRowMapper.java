package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;

import com.eatery.Cafe.Models.Supplier_Mail;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierMailRowMapper implements RowMapper<Supplier_Mail> {
    @Override
    public Supplier_Mail mapRow(ResultSet rs, int rowNum) throws SQLException {
        Supplier_Mail supplierMail = new Supplier_Mail();
        supplierMail.setSupplierId(rs.getLong("supplierId")); // Map the supplierId
        supplierMail.setEmail(rs.getString("email")); // Map the email
        return supplierMail;
    }
}
