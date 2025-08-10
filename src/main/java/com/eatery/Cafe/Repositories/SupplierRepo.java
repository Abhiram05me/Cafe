package com.eatery.Cafe.Repositories;

import java.util.Optional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.eatery.Cafe.Mappers.SupplierRowMapper;

// import com.eatery.Cafe.Exception_Handling.RepositoryException;
import com.eatery.Cafe.Models.Supplier;

@Repository
public class SupplierRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL queries
    private static final String INSERT_SUPPLIER = "INSERT INTO Supplier (name, city, state) VALUES (?, ?, ?)";
    private static final String UPDATE_SUPPLIER = "UPDATE Supplier SET name = ?, city = ?, state = ? WHERE supplierId = ?";
    private static final String DELETE_SUPPLIER = "DELETE FROM Supplier WHERE supplierId = ?";
    private static final String SELECT_SUPPLIER_BY_ID = "SELECT * FROM Supplier WHERE supplierId = ?";
    private static final String SELECT_ALL_SUPPLIERS = "SELECT * FROM Supplier";
    private static final String EXISTS_SUPPLIER_BY_ID = "SELECT COUNT(*) FROM Supplier WHERE supplierId = ?";

    // Other queries and methods...

    public boolean existsById(Long supplierId) {
        Integer count = jdbcTemplate.queryForObject(EXISTS_SUPPLIER_BY_ID, Integer.class, supplierId);
        return count != null && count > 0;
    }
    // Create or update supplier
    public void save(Supplier supplier) {
        if (supplier.getSupplierId() == null) {
            // Insert new supplier
            jdbcTemplate.update(INSERT_SUPPLIER, supplier.getName(), supplier.getCity(), supplier.getState());
        } else {
            // Update existing supplier
            jdbcTemplate.update(UPDATE_SUPPLIER, supplier.getName(), supplier.getCity(), supplier.getState(), supplier.getSupplierId());
        }
    }

    // Get supplier by ID
    public Optional<Supplier> findById(Long supplierId) {
        try {
            Supplier supplier = jdbcTemplate.queryForObject(SELECT_SUPPLIER_BY_ID, new SupplierRowMapper(), supplierId);
            return Optional.ofNullable(supplier);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    // Get all suppliers
    public List<Supplier> findAll() {
        return jdbcTemplate.query(SELECT_ALL_SUPPLIERS, new SupplierRowMapper());
    }

    // Delete supplier
    public void deleteById(Long supplierId) {
        jdbcTemplate.update(DELETE_SUPPLIER, supplierId);
    }
}
