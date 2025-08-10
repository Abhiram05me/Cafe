package com.eatery.Cafe.Repositories;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Time;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import com.eatery.Cafe.Mappers.OrderRowMapper;
import com.eatery.Cafe.Models.Dish;
import com.eatery.Cafe.Models.Order;
import com.eatery.Cafe.Mappers.DishRowMapper;

// @Repository
// public class OrderRepo {

//     @Autowired
//     private JdbcTemplate jdbcTemplate;

//     // Create a new order
//     public Long createOrder(Order order) {
//         try {
//             String sql = "INSERT INTO Orders (customerId, waiterId, date, time, status, tableId) VALUES (?, ?, ?, ?, ?, ?)";
//             jdbcTemplate.update(sql, order.getCustomerId(), order.getWaiterId(), order.getDate(), order.getTime(), order.getStatus(), order.getTableId());
//             return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error creating order", e);
//         }
//     }

//     // Read an order by ID
//     public Optional<Order> findOrderById(Long orderId) {
//         try {
//             String sql = "SELECT * FROM Orders WHERE orderId = ?";
//             Order order = jdbcTemplate.queryForObject(sql, new OrderRowMapper(), orderId);
//             return Optional.ofNullable(order);
//         } catch (EmptyResultDataAccessException e) {
//             return Optional.empty();
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error fetching order by ID", e);
//         }
//     }

//     // Update order details
//     public void updateOrder(Order order) {
//         try {
//             String sql = "UPDATE Orders SET customerId = ?, waiterId = ?, date = ?, time = ?, status = ?, tableId = ? WHERE orderId = ?";
//             jdbcTemplate.update(sql, order.getCustomerId(), order.getWaiterId(), order.getDate(), order.getTime(), order.getStatus(), order.getTableId(), order.getOrderId());
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error updating order", e);
//         }
//     }

//     // Delete an order
//     public void deleteOrderById(Long orderId) {
//         try {
//             String sql = "DELETE FROM Orders WHERE orderId = ?";
//             jdbcTemplate.update(sql, orderId);
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error deleting order", e);
//         }
//     }

//     // List all orders
//     public List<Order> findAllOrders() {
//         try {
//             String sql = "SELECT * FROM Orders";
//             return jdbcTemplate.query(sql, new OrderRowMapper());
//         } catch (DataAccessException e) {
//             throw new RuntimeException("Error fetching orders", e);
//         }
//     }
// }


@Repository
public class OrderRepo {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Save a new order
    public Order save(Order order) {
        String sql = "INSERT INTO orders (date, time, status, waiterid, tableid) VALUES (?, ?, ?, ?, ?)"; // Added waiter_id and table_id columns
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setDate(1, Date.valueOf(order.getDate()));
            ps.setTime(2, Time.valueOf(order.getTime()));
            ps.setString(3, order.getStatus());
            ps.setLong(4, order.getWaiterId()); // Set the waiter ID
            ps.setLong(5, order.getTableId()); // Assuming you have a tableId in your Order model
            return ps;
        }, keyHolder);

        // Retrieve the generated order ID
        Long orderId = keyHolder.getKey().longValue();
        order.setOrderId(orderId);

        return order;
    }



    //List all orders
    public List<Order> findAllOrders() {
        try {
            String sql = "SELECT o.* FROM Orders o " +
                     "LEFT JOIN Bill b ON o.orderId = b.orderId " +
                     "WHERE b.orderId IS NULL"; // Only select orders with no bill
            return jdbcTemplate.query(sql, new OrderRowMapper());
        } catch (DataAccessException e) {
            throw new RuntimeException("Error fetching orders", e);
        }
    } 


    public List<Order> findOrdersByWaiterId(Long waiterId) {
        String sql = "SELECT o.* FROM Orders o " +
                     "LEFT JOIN Bill b ON o.orderId = b.orderId " +
                     "WHERE b.orderId IS NULL and o.waiterId = ?";
        return jdbcTemplate.query(sql,new OrderRowMapper(),waiterId);
    }


    public Optional<Order> findById(Long orderId) {
        String sql = "SELECT * FROM Orders WHERE orderid = ?";
        return jdbcTemplate.query(sql,new OrderRowMapper(),orderId).stream().findFirst();
    }

    // public void updateOrder(Order order) {
    //     String sql = "UPDATE Orders SET customerid = ?, tableid = ?, status = ? WHERE orderid = ?";
    //     jdbcTemplate.update(sql, order.getCustomerId(), order.getTableId(), order.getStatus(), order.getOrderId());
    // }

    public void deleteOrder(Long orderId) {
        String sql = "DELETE FROM Orders WHERE orderid = ?";
        jdbcTemplate.update(sql, orderId);
    }
    // Add more methods as needed, e.g., find by ID, update, etc.

    public List<Dish> findAllByIds(Set<Long> dishIds) {
        if (dishIds == null || dishIds.isEmpty()) {
            return Collections.emptyList();
        }

        // Build SQL query with placeholders for IN clause
        String sql = "SELECT * FROM Dish WHERE dishId IN (" +
                     dishIds.stream().map(id -> "?").collect(Collectors.joining(", ")) + ")";

        Object[] params = dishIds.toArray();

        // Use DishRowMapper to map the result set to Dish objects
        return jdbcTemplate.query(sql,new DishRowMapper(),params);
    }

    public void updateOrderTableId(Long orderId, Long tableId) {
        String sql = "UPDATE orders SET tableid = ? WHERE orderid = ?";
        jdbcTemplate.update(sql, tableId, orderId);
    }

    public List<Order> findOrdersByChefId(Long chefId) {
        String sql = "SELECT o.* FROM Orders o " +
                     "LEFT JOIN Bill b ON o.orderId = b.orderId " +
                     "WHERE b.orderId IS NULL and o.chefid IS NULL";
        return jdbcTemplate.query(sql,new OrderRowMapper());
    }

    public List<Order> findOrdersByChef(Long chefId) {
        String sql = "SELECT o.* FROM Orders o " +
                     "LEFT JOIN Bill b ON o.orderId = b.orderId " +
                     "WHERE b.orderId IS NULL and o.chefid IS ?";
        return jdbcTemplate.query(sql,new OrderRowMapper(),chefId);
    }

    public void acceptOrder(Long orderId, Long chefId) {
        String sql = "UPDATE orders SET chefid = ? WHERE orderid = ?";
        jdbcTemplate.update(sql, chefId, orderId);
    }

}


