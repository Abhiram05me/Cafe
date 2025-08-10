package com.eatery.Cafe.Repositories;

import java.util.List;
import java.util.Optional;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.dao.EmptyResultDataAccessException;
// import org.springframework.jdbc.core.JdbcTemplate;
// import org.springframework.stereotype.Repository;

// import com.eatery.Cafe.Exception_Handling.RepositoryException;
// import com.eatery.Cafe.Mappers.BillRowMapper;
// import com.eatery.Cafe.Models.Bill;

// @Repository
// public class BillRepo {

//     @Autowired
//     private JdbcTemplate jdbcTemplate;

//     // Create a new bill
//     public Long createBill(Bill bill) {
//         try {
//             String sql = "INSERT INTO Bill (date, time, totalAmount, orderId, paymentMethod, isPaid) VALUES (?, ?, ?, ?, ?, ?)";
//             jdbcTemplate.update(sql, bill.getDate(), bill.getTime(), bill.getTotalAmount(), bill.getOrderId(), bill.getPaymentMethod(), bill.isPaid());
//             return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to create a bill.", e);
//         }
//     }

//     // Find a bill by ID
//     public Optional<Bill> findBillById(Long billId) {
//         try {
//             String sql = "SELECT * FROM Bill WHERE billId = ?";
//             Bill bill = jdbcTemplate.queryForObject(sql, new BillRowMapper(), billId);
//             return Optional.ofNullable(bill);
//         } catch (EmptyResultDataAccessException e) {
//             return Optional.empty();
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to retrieve bill by ID.", e);
//         }
//     }

//     // Find bills by Order ID
//     public Optional<Bill> findBillByOrderId(Long orderId) {
//         try {
//             String sql = "SELECT * FROM Bill WHERE orderId = ?";
//             Bill bill = jdbcTemplate.queryForObject(sql, new BillRowMapper(), orderId);
//             return Optional.ofNullable(bill);
//         } catch (EmptyResultDataAccessException e) {
//             return Optional.empty();
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to retrieve bill by Order ID.", e);
//         }
//     }

//     // Update a bill
//     public void updateBill(Bill bill) {
//         try {
//             String sql = "UPDATE Bill SET totalAmount = ?, paymentMethod = ?, isPaid = ? WHERE billId = ?";
//             jdbcTemplate.update(sql, bill.getTotalAmount(), bill.getPaymentMethod(), bill.isPaid(), bill.getBillId());
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to update bill.", e);
//         }
//     }

//     // Delete a bill by ID
//     public void deleteBillById(Long billId) {
//         try {
//             String sql = "DELETE FROM Bill WHERE billId = ?";
//             jdbcTemplate.update(sql, billId);
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to delete bill.", e);
//         }
//     }
    
//     // List all bills
//     public List<Bill> findAllBills() {
//         try {
//             String sql = "SELECT * FROM Bill";
//             return jdbcTemplate.query(sql, new BillRowMapper());
//         } catch (Exception e) {
//             throw new RepositoryException("Failed to retrieve all bills.", e);
//         }
//     }
// }

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.eatery.Cafe.Models.Bill;
import com.eatery.Cafe.Mappers.BillRowMapper;

@Repository
public class BillRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertBill(Bill bill) {
        String sql = "INSERT INTO Bill (orderId, date, time, totalAmount, paymentMethod, isPaid) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
    
        jdbcTemplate.update(sql,
            bill.getOrderId(),       // Primary key and foreign key to Orders
            bill.getDate(),
            bill.getTime(),
            bill.getTotalAmount(),
            bill.getPaymentMethod(),
            bill.isPaid()
        );
    }

    public Optional<Bill> findByOrderId(Long orderId) {
        String sql = "SELECT * FROM bill WHERE orderId = ?";
        try {
            return Optional.of(jdbcTemplate.queryForObject(sql,new BillRowMapper(),orderId));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty(); // Handle gracefully
        }
    }


    // Method to update the bill's payment status
    public void updateBillPayment(Long orderId, String paymentMethod) {
        String sql = "UPDATE bill SET paymentmethod = ?, ispaid = TRUE WHERE orderid = ?";
        jdbcTemplate.update(sql, paymentMethod, orderId);
    }

    // Method to fetch all paid bills
    public List<Bill> findAllPaidBills() {
        String sql = "SELECT * FROM bill WHERE ispaid = true"; // Adjust the table name and column names as needed
        return jdbcTemplate.query(sql, new BillRowMapper());
    }

    // Method to fetch all unpaid bills
    public List<Bill> findAllPendingBills() {
        String sql = "SELECT * FROM bill WHERE ispaid = false"; // Adjust the table name and column names as needed
        return jdbcTemplate.query(sql, new BillRowMapper());
    }

    
}

