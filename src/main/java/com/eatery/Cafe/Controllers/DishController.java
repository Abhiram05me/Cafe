package com.eatery.Cafe.Controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.eatery.Cafe.Models.Dish;
import com.eatery.Cafe.Models.Order_Dish;
import com.eatery.Cafe.Services.DishService;
import com.eatery.Cafe.Services.OrderService;

@Controller
@RequestMapping("/dishes")
public class DishController {
       
    @Autowired
    private DishService dishService;
    @Autowired
    private OrderService orderService;

    // Display the list of dishes
    @GetMapping
    public String listDishes(Model model, @RequestParam(required = false) Long currentOrderId) {
        List<Dish> dishes = dishService.getAllDishes();
        List<Long> addedDishIds = new ArrayList<>();
        if (currentOrderId != null) {
            List<Order_Dish> orderDishes = orderService.findOrderDishesByOrderId(currentOrderId);
            for (Order_Dish orderDish : orderDishes) {
                addedDishIds.add(orderDish.getDishId());
            }
        }

        // Filter the list to include only dishes not already added to the order
        List<Dish> availableDishes = dishes.stream()
                                            .filter(dish -> !addedDishIds.contains(dish.getDishId()))
                                            .collect(Collectors.toList());
    
        model.addAttribute("dishes", availableDishes);
        model.addAttribute("currentOrderId", currentOrderId);
        // System.err.println(currentOrderId);
        return "dish_list";
    }


    // Display the form to create a new dish
    @GetMapping("/new")
    public String showCreateDishForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish_form";
    }

    // Display the form to edit an existing dish
    @GetMapping("/{id}/edit")
    public String showEditDishForm(@PathVariable Long id, Model model) {
        Optional<Dish> dish = dishService.getDishById(id);
        if (dish.isPresent()) {
            model.addAttribute("dish", dish.get());
            return "dish_form"; 
        }
        return "redirect:/dishes"; 
    }

    // Create a new dish
    @PostMapping("/save")
    public String createDish(@ModelAttribute Dish dish) {
        dishService.createDish(dish);
        return "redirect:/dishes"; 
    }

    // Update an existing dish
    @PostMapping("/{id}")
    public String updateDish(@PathVariable Long id, @ModelAttribute Dish dish) {
        System.err.println(id);
        System.out.println(dish);
        dishService.updateDish(id, dish);
        return "redirect:/dishes"; // Redirect to the list after update
    }

    // Delete a dish
    @GetMapping("/{id}/delete")
    public String deleteDish(@PathVariable Long id) {
        dishService.deleteDish(id);
        return "redirect:/dishes"; // Redirect to the list after deletion
    }

    // Search by Category
    @GetMapping("/search")
    public String searchDishesByCategory(@RequestParam("category") String category,@RequestParam(required = false) Long currentOrderId,Model model) {
        List<Dish> dishes = dishService.getDishesByCategory(category);
        if(dishes.size()==0)  dishes = dishService.getAllDishes();
        List<Long> addedDishIds = new ArrayList<>();
        if (currentOrderId != null) {
            List<Order_Dish> orderDishes = orderService.findOrderDishesByOrderId(currentOrderId);
            for (Order_Dish orderDish : orderDishes) {
                addedDishIds.add(orderDish.getDishId());
            }
        }

        // Filter the list to include only dishes not already added to the order
        List<Dish> availableDishes = dishes.stream()
                                            .filter(dish -> !addedDishIds.contains(dish.getDishId()))
                                            .collect(Collectors.toList());
    
        model.addAttribute("dishes", availableDishes);
        model.addAttribute("currentOrderId", currentOrderId);
        // System.err.println("hai"+currentOrderId+"hello");
        model.addAttribute("selectedCategory", category);
        return "dish_list";
    }   
}






// Get the authentication object to check roles
    // Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    // // Check if the user has ROLE_OWNER or ROLE_ADMIN for admin functionalities
    // model.addAttribute("isAdmin", authentication.getAuthorities().stream()
    //         .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_OWNER") ||
    //                                       grantedAuthority.getAuthority().equals("ROLE_ADMIN")));

    // // Check if the user has ROLE_WAITER for waiter functionalities
    // model.addAttribute("isWaiter", authentication.getAuthorities().stream()
    //         .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_WAITER")));

    // Return Thymeleaf template for the list of dishes

