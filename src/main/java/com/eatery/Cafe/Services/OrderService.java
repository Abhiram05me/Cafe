package com.eatery.Cafe.Services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Exception_Handling.ServiceException;
import com.eatery.Cafe.Models.Order;
import com.eatery.Cafe.Models.Order_Dish;
import com.eatery.Cafe.Repositories.OrderDishRepo;
import com.eatery.Cafe.Repositories.OrderRepo;
import com.eatery.Cafe.dto.BasketDTO;
import com.eatery.Cafe.dto.OrderUpdateDTO;

// @Service
// public class OrderService {

//     @Autowired
//     private OrderRepo orderRepo;

//     @Autowired
//     private OrderDishRepo orderDishRepo;

//     // Create a new order
//     public Long createOrder(Order order) {
//         try {
//             return orderRepo.createOrder(order);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to create order", e);
//         }
//     }

//     // Get an order by ID
//     public Optional<Order> findOrderById(Long orderId) {
//         try {
//             return orderRepo.findOrderById(orderId);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to retrieve order", e);
//         }
//     }

//     // Update an order
//     public void updateOrder(Order order) {
//         try {
//             orderRepo.updateOrder(order);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to update order", e);
//         }
//     }

//     // Delete an order
//     public void deleteOrderById(Long orderId) {
//         try {
//             orderRepo.deleteOrderById(orderId);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to delete order", e);
//         }
//     }

//     // Get all orders
//     public List<Order> findAllOrders() {
//         try {
//             return orderRepo.findAllOrders();
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to retrieve orders", e);
//         }
//     }

//     // Add a dish to an order
//     public void addDishToOrder(Order_Dish orderDish) {
//         try {
//             orderDishRepo.addDishToOrder(orderDish);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to add dish to order", e);
//         }
//     }

//     // Get all dishes in a specific order
//     public List<Order_Dish> findDishesByOrderId(Long orderId) {
//         try {
//             return orderDishRepo.findDishesByOrderId(orderId);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to retrieve dishes for order", e);
//         }
//     }

//     // Update dish quantity in an order
//     public void updateDishQuantity(Long orderId, Long dishId, int newQuantity) {
//         try {
//             orderDishRepo.updateDishQuantity(orderId, dishId, newQuantity);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to update dish quantity", e);
//         }
//     }

//     // Delete a dish from an order
//     public void deleteDishFromOrder(Long orderId, Long dishId) {
//         try {
//             orderDishRepo.deleteDishFromOrder(orderId, dishId);
//         } catch (RuntimeException e) {
//             throw new ServiceException("Failed to delete dish from order", e);
//         }
//     }
// }



@Service
public class OrderService {

    private final OrderRepo orderRepository;
    private final OrderDishRepo orderDishRepo;

    public OrderService(OrderRepo orderRepository, OrderDishRepo orderDishRepo) {
        this.orderRepository = orderRepository;
        this.orderDishRepo = orderDishRepo;
    }

    public void placeOrder(List<BasketDTO> orderDishes,Long tableId,Long waiterId) {
        Order order = new Order();
        order.setDate(LocalDate.now());
        order.setTime(LocalTime.now());
        order.setStatus("Pending");
        order.setWaiterId(waiterId);
        order.setTableId(tableId);
        // Save the order (with null customerId for now)
        Order savedOrder = orderRepository.save(order);

        // Save each Order_Dish linked to the new order
        Order_Dish orderDish=new Order_Dish();
        for (BasketDTO var : orderDishes) {
            orderDish.setOrderId(savedOrder.getOrderId());
            orderDish.setDishId(var.getDishId());
            orderDish.setQuantityOrdered(var.getQuantityOrdered());
            orderDish.setStatus("Pending");
            orderDishRepo.save(orderDish);
        }
    }

        // Get all orders
    public List<Order> findAllOrders() {
        try {
            return orderRepository.findAllOrders();
        } catch (RuntimeException e) {
            throw new ServiceException("Failed to retrieve orders", e);
        }
    }

    public List<Order> findOrdersByWaiterId(Long waiterId) {
        return orderRepository.findOrdersByWaiterId(waiterId);
    }

    public Order findById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ServiceException("Order not found for ID: " + orderId));
    }

    public List<Order_Dish> findOrderDishesByOrderId(Long orderId) {
        return orderDishRepo.findByOrderId(orderId);
    }

    // public void updateOrder(Long orderId, Order updatedOrder, Map<Long, Integer> dishQuantities) {
    //     orderRepository.updateOrder(updatedOrder);
    //     orderDishRepo.updateOrderDishes(orderId, dishQuantities);
    // }

    public void deleteOrder(Long orderId) {
        orderRepository.deleteOrder(orderId);
    }

    public void updateOrder(OrderUpdateDTO orderUpdateDTO) {
        // Update the table ID for the order
        orderRepository.updateOrderTableId(orderUpdateDTO.getOrderId(), orderUpdateDTO.getTableId());

        // Update the dish quantities
        if(orderUpdateDTO.getDishQuantities() != null && !orderUpdateDTO.getDishQuantities().isEmpty())orderDishRepo.updateOrderDishes(orderUpdateDTO.getOrderId(), orderUpdateDTO.getDishQuantities());

    }

    public void addDishToOrder(Long orderId, Long dishId) {
        Order_Dish newOrderDish = new Order_Dish();
                newOrderDish.setOrderId(orderId);
                newOrderDish.setDishId(dishId);
                newOrderDish.setQuantityOrdered(1); // Default quantity
                newOrderDish.setStatus("Pending"); // Default status
                orderDishRepo.save(newOrderDish);
    }

    public void updateDishStatus(Long orderId, Long dishId, String newStatus) throws ServiceException {
        // Logic to check if the status update is allowed (e.g., based on current status or role)
        // You might fetch the order_dish record and check its current status
    
        // Perform the status update using the repository
        orderDishRepo.updateStatus(orderId, dishId, newStatus);
    }

	public List<Order> findOrdersByChefId(Long chefId) {
		return  orderRepository.findOrdersByChefId(chefId);
	}
}


