package com.eatery.Cafe.Mappers;

import org.springframework.jdbc.core.RowMapper;

import com.eatery.Cafe.Models.Bill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class BillRowMapper implements RowMapper<Bill> {
    @Override
    public Bill mapRow(ResultSet rs, int rowNum) throws SQLException {
        Bill bill = new Bill();
        bill.setDate(rs.getObject("date", LocalDate.class)); // Map date
        bill.setTime(rs.getObject("time", LocalTime.class)); // Map time as LocalTime
        bill.setTotalAmount(rs.getDouble("totalAmount")); // Map totalAmount
        bill.setOrderId(rs.getLong("orderId")); // Map orderId
        bill.setPaymentMethod(rs.getString("paymentMethod")); // Map paymentMethod
        bill.setPaid(rs.getBoolean("isPaid")); // Map isPaid
        return bill;
    }
}

