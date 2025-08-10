package com.eatery.Cafe.Repositories;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.eatery.Cafe.Mappers.OrderDishRowMapper;
import com.eatery.Cafe.Models.Order_Dish;

// @Repository
// public class OrderDishRepo {

//     @Autowired
//     private JdbcTemplate jdbcTemplate;

//     // Add a dish to an order
//     public void addDishToOrder(Order_Dish orderDish) {
//         try {
//             String sql = "INSERT INTO Order_Dish (orderId, dishId, quantityOrdered, status) VALUES (?, ?, ?, ?)";
//             jdbcTemplate.update(sql, orderDish.getOrderId(), orderDish.getDishId(), orderDish.getQuantityOrdered(), orderDish.getStatus());
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error adding dish to order", e);
//         }
//     }

//     // Read all dishes for a specific order
//     public List<Order_Dish> findDishesByOrderId(Long orderId) {
//         try {
//             String sql = "SELECT * FROM Order_Dish WHERE orderId = ?";
//             return jdbcTemplate.query(sql, new OrderDishRowMapper(), orderId);
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error fetching dishes for order", e);
//         }
//     }

//     // Update the quantity of a dish in an order
//     public void updateDishQuantity(Long orderId, Long dishId, int newQuantity) {
//         try {
//             String sql = "UPDATE Order_Dish SET quantityOrdered = ? WHERE orderId = ? AND dishId = ?";
//             jdbcTemplate.update(sql, newQuantity, orderId, dishId);
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error updating dish quantity", e);
//         }
//     }

//     // Delete a dish from an order
//     public void deleteDishFromOrder(Long orderId, Long dishId) {
//         try {
//             String sql = "DELETE FROM Order_Dish WHERE orderId = ? AND dishId = ?";
//             jdbcTemplate.update(sql, orderId, dishId);
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error deleting dish from order", e);
//         }
//     }
// }



@Repository
public class OrderDishRepo {

    private final JdbcTemplate jdbcTemplate;

    public OrderDishRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Save a new Order_Dish
    public void save(Order_Dish orderDish) {
        String sql = "INSERT INTO orderdish (orderid, dishid, quantityordered, status) VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                orderDish.getOrderId(),
                orderDish.getDishId(),
                orderDish.getQuantityOrdered(),
                orderDish.getStatus());
    }

    // Add more methods as needed, e.g., find by order ID, etc.

    public List<Order_Dish> findByOrderId(Long orderId) {
        String sql = "SELECT * FROM OrderDish WHERE orderid = ?";
        return jdbcTemplate.query(sql, new OrderDishRowMapper(),orderId);
    }

    public void updateOrderDishes(Long orderId, Map<Long, Integer> dishQuantities) {
        for (Map.Entry<Long,Integer> entry : dishQuantities.entrySet()) {
            String sql = "UPDATE OrderDish SET quantityOrdered = ? WHERE orderid = ? AND dishid = ?";
            jdbcTemplate.update(sql, entry.getValue(), orderId, entry.getKey());
        }
    }

    public void updateStatus(Long orderId, Long dishId, String newStatus) {
        System.err.println("hello:"+dishId+"hai");
        String sql = "UPDATE orderdish SET status = ? WHERE orderId = ? AND dishId = ?";
        jdbcTemplate.update(sql, newStatus, orderId, dishId);
    }

}

