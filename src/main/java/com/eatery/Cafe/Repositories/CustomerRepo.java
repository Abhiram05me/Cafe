package com.eatery.Cafe.Repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.eatery.Cafe.Models.Customer;

@Repository
public class CustomerRepo {
       @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL query to insert customer data
    private static final String INSERT_CUSTOMER_SQL = "INSERT INTO customer (firstname, lastname, city, phoneno, userid, email) VALUES (?, ?, ?, ?, ?, ?)";

    public void save(Customer customer) {
        jdbcTemplate.update(INSERT_CUSTOMER_SQL,
            customer.getFirstName(),
            customer.getLastName(),
            customer.getCity(),
            customer.getPhoneNo(),
            customer.getUserId(),   // userId is passed here
            customer.getEmail()
        );
    }
}
