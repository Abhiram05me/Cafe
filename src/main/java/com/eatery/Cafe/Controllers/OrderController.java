package com.eatery.Cafe.Controllers;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
// import java.util.Optional;
// import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.eatery.Cafe.Models.Bill;
// import com.eatery.Cafe.Models.Chef;
import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Models.Order;
import com.eatery.Cafe.Models.Order_Dish;
// import com.eatery.Cafe.Repositories.ChefRepo;
import com.eatery.Cafe.Repositories.OrderRepo;
import com.eatery.Cafe.Services.BillService;
import com.eatery.Cafe.Services.ChefService;
import com.eatery.Cafe.Services.DishService;
import com.eatery.Cafe.Services.MyUserService;
import com.eatery.Cafe.Services.OrderService;
import com.eatery.Cafe.Services.WaiterService;
import com.eatery.Cafe.dto.OrderUpdateDTO;

import jakarta.servlet.http.HttpSession;

import com.eatery.Cafe.Exception_Handling.ServiceException;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private MyUserService myUserService;
    @Autowired
    private WaiterService waiterService;
    @Autowired
    private DishService dishService;
    @Autowired
    private BillService billService; 
    @Autowired
    private ChefService chefService;

    @Autowired
    private OrderRepo orderRepo;

    @GetMapping
    public String listOrders(Model model) {
        try {
            // Get the authenticated user's username
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
    
            MyUser myUser = myUserService.findByUsername(username);
            if (myUser == null) {
                model.addAttribute("error", "User not found.");
                return "order_list";
            }
    
            // Check if the user is a waiter and fetch their orders if true
            Long waiterId = waiterService.findWaiterIdByUsername(username);
            // Check if the user is a waiter and fetch their orders if true
            Long chefId = chefService.findChefIdByUsername(username);
            List<Order> orders;
    
            if (waiterId != null) {
                orders = orderService.findOrdersByWaiterId(waiterId);
            } 
            else if(chefId != null){
                System.err.println("hello");
                orders = orderService.findOrdersByChefId(chefId); 
            }
            else {
                orders = orderService.findAllOrders();
            }
            //  System.err.println(orders);
            model.addAttribute("orders", orders);
    
        } catch (ServiceException e) {
            model.addAttribute("error", e.getMessage());
        }
    
        return "order_list"; // Adjust to your template
    }
    

    // DELETE method to delete an order
    @PreAuthorize("hasAnyRole('WAITER')")
    @GetMapping("/{id}/delete")
    public String deleteOrder(@PathVariable("id") Long orderId, Model model) {
        try {
            orderService.deleteOrder(orderId);
        } catch (ServiceException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/orders";
    }


    @PreAuthorize("hasAnyRole('WAITER', 'CHEF','OWNER')")
    @GetMapping("/{id}/edit")
    public String showEditOrderForm(@PathVariable("id") Long orderId, HttpSession session, Model model) {
        try {
            Order order = orderService.findById(orderId);
            if (order == null) {
                model.addAttribute("error", "Order not found.");
                return "redirect:/orders";
            }

            List<Order_Dish> orderDishes = orderService.findOrderDishesByOrderId(orderId);

                        OrderUpdateDTO orderUpdateDTO = new OrderUpdateDTO();
                        orderUpdateDTO.setOrderId(orderId);
                        orderUpdateDTO.setTableId(order.getTableId());
                        Map<Long, String> dishStatuses = new HashMap<>();
                        Map<Long, Integer> dishQuantities = new HashMap<>();

            for (Order_Dish orderDish : orderDishes) {
                dishQuantities.put(orderDish.getDishId(), orderDish.getQuantityOrdered());
                dishStatuses.put(orderDish.getDishId(), orderDish.getStatus());
            }

                        orderUpdateDTO.setDishQuantities(dishQuantities);
                        orderUpdateDTO.setDishStatuses(dishStatuses);

            // System.out.println(orderUpdateDTO);

            model.addAttribute("orderUpdateDTO", orderUpdateDTO);
            model.addAttribute("dishes", dishService.getAllDishesByIds(dishQuantities.keySet())); // Fetch dish details for display
             
            // Get the bill using the service method
            Bill bill = billService.getBill(orderId).orElse(null);
            model.addAttribute("bill",bill);
            // System.out.println(bill);

                
            return "order_edit_form";
        } catch (ServiceException e) {
            model.addAttribute("error", e.getMessage());
            e.printStackTrace(); // Log the exception
            return "redirect:/orders";
        }
   }

    @PreAuthorize("hasAnyRole('WAITER', 'CHEF','OWNER')")
    @PostMapping("/{id}/edit/order")
    public String updateOrder(@ModelAttribute OrderUpdateDTO orderUpdateDTO,Principal principal) {
        
        System.out.println("Received orderUpdateDTO: " + orderUpdateDTO);
        orderService.updateOrder(orderUpdateDTO);
        if(orderUpdateDTO.getDishStatuses() != null && !orderUpdateDTO.getDishStatuses().isEmpty()){
                for (Map.Entry<Long, String> entry : orderUpdateDTO.getDishStatuses().entrySet()) {
                    Long dishId = entry.getKey();
                    String newStatus = entry.getValue();
                      
                    try {
                        // Call updateDishStatus to update each dish's status
                        System.out.println(newStatus);
                        orderService.updateDishStatus(orderUpdateDTO.getOrderId(), dishId, newStatus);
                    } catch (ServiceException e) {
                        // Handle the exception (e.g., log it, add error messages, etc.)
                        System.err.println("Error updating status for dish " + dishId + ": " + e.getMessage());
                    }
                }
        }
        System.out.println("hello");
        return "redirect:/orders"; 
    } 

    @PreAuthorize("hasAnyRole('WAITER', 'OWNER')")
    @PostMapping("/addToOrder")
    public String addToOrder(@RequestParam Long dishId, @RequestParam Long orderId) {
        try {
            // Call your service to add the dish to the order
            orderService.addDishToOrder(orderId, dishId);
            return "redirect:/orders/" + orderId + "/edit"; // Redirect back to the orders page after adding
        } catch (ServiceException e) {
            // Handle the exception, maybe redirect back with an error message
            return "redirect:/dishes?error=" + e.getMessage();
        }
    }


    @GetMapping("/accept/{orderId}")
    public String acceptOrder(@PathVariable Long orderId, Principal principal, Model model) {
        try {
            // Get the logged-in chef ID from the security context
             // Get the authenticated user's username
             String username = SecurityContextHolder.getContext().getAuthentication().getName();
             MyUser myUser = myUserService.findByUsername(username);
             if (myUser == null) {
                 model.addAttribute("error", "User not found.");
                 return "order_list";
             }
             Long chefId = chefService.findChefIdByUsername(username);
            // Update the order status to "Accepted"
            orderRepo.acceptOrder(orderId, chefId);

            // Add chef and order details to the model to pass to the view
            return "redirect:/orders/chef"; // A view confirming the order was accepted

        } catch (Exception e) {
            // Handle errors and redirect or display an error message
            return "redirect:/orders"; // Or a custom error page
        }
    }

    @GetMapping("/chef")
    public String acceptedorders(Model model) {
        try {
            // Get the logged-in chef ID from the security context
             // Get the authenticated user's username
             String username = SecurityContextHolder.getContext().getAuthentication().getName();
             MyUser myUser = myUserService.findByUsername(username);
             if (myUser == null) {
                 model.addAttribute("error", "User not found.");
                 return "order_list";
             }
             Long chefId = chefService.findChefIdByUsername(username);
            // Update the order status to "Accepted"
            orderRepo.findOrdersByChef(chefId);

            // Add chef and order details to the model to pass to the view
            return "order_list"; // A view confirming the order was accepted

        } catch (Exception e) {
            // Handle errors and redirect or display an error message
            return "redirect:/orders"; // Or a custom error page
        }
    }
}


//     @PostMapping("/updateDishStatus")
//     public String updateDishStatus(@RequestParam Long orderId,
//                                 @RequestParam Long dishId,
//                                 @RequestParam String newStatus,
//                                 RedirectAttributes redirectAttributes) {
//         try {
//             // Call the service method to update the status of the dish in the order
//             // System.err.println(newStatus);
//             // System.err.println("hello");
//             // System.err.println(orderId);
//             System.err.println("hello");

//             orderService.updateDishStatus(orderId, dishId, newStatus);

//             // Add a success message to display after redirect
//             redirectAttributes.addFlashAttribute("message", "Dish status updated successfully.");
//         } catch (ServiceException e) {
//             // Add an error message to display if there was an exception
//             System.err.println("hello");
//             redirectAttributes.addFlashAttribute("error", "Failed to update dish status: " + e.getMessage());
//         }

//         // Redirect back to the order edit page
//         return "redirect:/orders/" + orderId + "/edit";
// }





// @PostMapping("/updateQuantity/{orderId}")
    // public String updateQuantity(@PathVariable Long orderId, @RequestParam Long dishId, @RequestParam int quantity,RedirectAttributes redirectAttributes) {
    //     // Call service method to update the quantity for the given order and dish
    //     orderService.updateDishQuantity(orderId, dishId, quantity);
    //     redirectAttributes.addFlashAttribute("message", "Dish quantity updated in the basket successfully.");
    //     return "redirect:/orders/" + orderId + "/edit";
    // }

    // @PostMapping("/removeFromBasket/{orderId}")
    // public String removeFromBasket(@PathVariable Long orderId, @RequestParam Long dishId, RedirectAttributes redirectAttributes) {
    //     // Call service method to remove the dish from the order
    //     orderService.removeDishFromOrder(orderId, dishId);
        
    //     // Optional: Add success message
    //     redirectAttributes.addFlashAttribute("message", "Dish removed from basket successfully.");

    //     // Redirect to the edit page of the specified order
    //     return "redirect:/orders/" + orderId + "/edit";


//     // GET method to display edit form for an order or view the basket
// @GetMapping("/{id}/edit")
// public String showEditOrderForm(@PathVariable("id") Long orderId, HttpSession session, Model model) {
//     try {
//         // Fetch order by ID
//         Order order = orderService.findById(orderId);
        
//         // Fetch associated Order_Dish entries
//         List<Order_Dish> orderDishes = orderService.findOrderDishesByOrderId(orderId);
        
//         // Create a map to hold Dish objects by their ID
//         Map<Long, Dish> dishMap = new HashMap<>();
        
//         // Retrieve each Dish based on dishId in Order_Dish and add to the map
//         for (Order_Dish orderDish : orderDishes) {
//             Dish dish = dishService.getDishById(orderDish.getDishId())
//                 .orElseThrow(() -> new ServiceException("Dish not found for ID: " + orderDish.getDishId()));
//             dishMap.put(dish.getDishId(), dish); // Add to the map
//         }

//         // Add attributes to the model
//         model.addAttribute("order", order); // Pass the order to the model
//         model.addAttribute("basket", orderDishes); // Pass the basket if needed
//         model.addAttribute("dishes", dishMap); // Pass the dish map to the model

//         return "basket"; // Render the basket.html template
//     } catch (ServiceException e) {
//         model.addAttribute("error", e.getMessage());
//         return "redirect:/orders"; // Redirect to orders in case of error
//     }
// }

