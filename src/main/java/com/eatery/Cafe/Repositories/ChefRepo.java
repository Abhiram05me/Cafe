package com.eatery.Cafe.Repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.eatery.Cafe.Mappers.ChefRowMapper;
import com.eatery.Cafe.Models.Chef;
import com.eatery.Cafe.Models.Chef_phone;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

@Repository
public class ChefRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    

    // Fetch all chefs
    public List<Chef> findAll() {
        String sql = "SELECT * FROM chef"; // Adjust table name as necessary
        return jdbcTemplate.query(sql, new ChefRowMapper());
    }
    
    //find all working Chefs
    public List<Chef> findAllWorkingChefs() {
        String sql = "SELECT * FROM chef WHERE userId IS NOT NULL"; // Adjust table name as necessary
        return jdbcTemplate.query(sql, new ChefRowMapper());
    }

    // Fetch chef by ID
    public Optional<Chef> findById(Long chefId) {
        String sql = "SELECT * FROM chef WHERE chefId = ?";
        try {
            Chef chef = jdbcTemplate.queryForObject(sql,new ChefRowMapper(),chefId);
            return Optional.ofNullable(chef);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty(); // Return empty if no result found
        }
    }


    




    public Long save(Chef chef) {
        if (chef.getChefId() == null) {
            // Insert new chef and retrieve generated ID
            String sql = "INSERT INTO chef (name, salary, accountNo, streetAddress, city, userId, chefEmail) VALUES (?, ?, ?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();
    
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"chefId"});
                ps.setString(1, chef.getName());
                ps.setDouble(2, chef.getSalary());
                ps.setString(3, chef.getAccountNo());
                ps.setString(4, chef.getStreetAddress());
                ps.setString(5, chef.getCity());
                ps.setLong(6, chef.getUserId());
                ps.setString(7, chef.getEmail()); // Set email field
                return ps;
            }, keyHolder);
    
            // Set the generated ID to chef and return it
            chef.setChefId(keyHolder.getKey().longValue());
            return chef.getChefId();
        } else {
            // Update existing chef
            String sql = "UPDATE chef SET name = ?, salary = ?, accountNo = ?, streetAddress = ?, city = ?, userId = ?, email = ? WHERE chefId = ?";
            jdbcTemplate.update(sql, chef.getName(), chef.getSalary(), chef.getAccountNo(),
                    chef.getStreetAddress(), chef.getCity(), chef.getUserId(), chef.getEmail(), chef.getChefId()); // Set email in update
    
            return chef.getChefId();
        }
    }
    


    // Delete chef by ID
    public void deleteById(Long chefId) {
        String sql = "DELETE FROM chef WHERE chefId = ?";
        jdbcTemplate.update(sql, chefId);
    }

    public void save_Phone(Chef_phone chefPhone) {
        String sql = "INSERT INTO ChefPhone (chefId, phone) VALUES (?, ?)";
        jdbcTemplate.update(sql, chefPhone.getChefId(), chefPhone.getPhone());
    }

    public List<String> getPhonesByChefId(Long chefId) {
        String sql = "SELECT phone FROM chefphone WHERE chefId = ?";
        return jdbcTemplate.queryForList(sql, String.class,chefId);
    }

    public Chef findByUserId(Long userId) {
        String sql = "SELECT * FROM Chef WHERE userId = ?";
        
        try {
            return jdbcTemplate.queryForObject(sql, new ChefRowMapper(), userId);
        } catch (EmptyResultDataAccessException e) {
            return null; // Or handle the case as per your requirement
        }
    }
    
}

