package com.eatery.Cafe.Repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.eatery.Cafe.Mappers.DishRowMapper;
import com.eatery.Cafe.Models.Dish;

@Repository
public class DishRepo {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL query to select all dishes
    private static final String GET_ALL_DISHES_QUERY = "SELECT * FROM Dish";

    // Method to get all dishes
    public List<Dish> findAll() {
        return jdbcTemplate.query(GET_ALL_DISHES_QUERY, new DishRowMapper());
    }

    // Find a dish by its ID
    public Optional<Dish> findById(Long id) {
        try {
            String sql = "SELECT * FROM Dish WHERE dishId = ?";
            Dish dish = jdbcTemplate.queryForObject(sql, new DishRowMapper(), id);
            return Optional.ofNullable(dish);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving dish with id: " + id, e);
        }
    }

    // Save a new dish
    public void save(Dish dish) {
        try {
            String sql = "INSERT INTO Dish (name, type, price, category) VALUES (?, ?, ?, ?)";
            jdbcTemplate.update(sql, dish.getName(), dish.getType(), dish.getPrice(), dish.getCategory());
        } catch (Exception e) {
            throw new RuntimeException("Error saving dish", e);
        }
    }

    // Update an existing dish
    public void update(Dish dish) {
        try {
            String sql = "UPDATE Dish SET name = ?, type = ?, price = ?, category = ? WHERE dishId = ?";
            jdbcTemplate.update(sql, dish.getName(), dish.getType(), dish.getPrice(), dish.getCategory(), dish.getDishId());
        } catch (Exception e) {
            throw new RuntimeException("Error updating dish with id: " + dish.getDishId(), e);
        }
    }

    // Delete a dish by its ID
    public void deleteById(Long id) {
        try {
            String sql = "DELETE FROM Dish WHERE dishId = ?";
            jdbcTemplate.update(sql, id);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting dish with id: " + id, e);
        }
    }

    // Find dishes by category
    public List<Dish> findByCategory(String category) {
        String sql = "SELECT * FROM Dish WHERE category = ?";
        return jdbcTemplate.query(sql, new DishRowMapper(), category);
    }

    // Search dishes by name
    public List<Dish> findByName(String name) {
        String sql = "SELECT * FROM Dish WHERE name LIKE ?";
        return jdbcTemplate.query(sql, new DishRowMapper(), "%" + name + "%");
    }

    public double findPriceByDishId(Long dishId) {
        String sql = "SELECT price FROM Dish WHERE dishid = ?";
        return jdbcTemplate.queryForObject(sql,Double.class,dishId);
    }
    
}
