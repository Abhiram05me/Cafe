package com.eatery.Cafe.Controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.eatery.Cafe.Models.Dish;
import com.eatery.Cafe.Services.DishService;
import com.eatery.Cafe.Services.MyUserService;
import com.eatery.Cafe.Services.OrderService;
import com.eatery.Cafe.Services.WaiterService;
import com.eatery.Cafe.dto.BasketDTO;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/waiter")
@SuppressWarnings({ "unchecked" })
public class BasketController {


    @SuppressWarnings("unused")
    @Autowired 
    private MyUserService myUserService;

    @Autowired
    private WaiterService waiterService;

    @Autowired
    private  OrderService orderService;

    @Autowired
    private  DishService dishService;

    public BasketController(OrderService orderService, DishService dishService) {
        this.orderService = orderService;
        this.dishService = dishService;
    }

    @PostMapping("/addToBasket")
    public String addToBasket(@ModelAttribute BasketDTO basketDTO,  HttpSession session, RedirectAttributes redirectAttributes) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");
       System.err.println(basketDTO);
        if (basket == null) {
            basket = new ArrayList<>(); // Initialize if not present
        }

        Optional<Dish> optionalDish = dishService.getDishById(basketDTO.getDishId());
        if (optionalDish.isPresent()) {
            basket.add(basketDTO);
            System.out.println("Basket after adding dish: " + basket);
            session.setAttribute("basket", basket); 
            redirectAttributes.addFlashAttribute("successMessage", "Dish added to basket!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Dish not found.");
        }

        return "redirect:/dishes";
    }



    @GetMapping("/viewBasket")
    public String viewBasket(HttpSession session, Model model) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");
    
        // Map to hold Dish objects by their ID
        Map<Long, Dish> dishMap = new HashMap<>();
    
        if (basket != null && !basket.isEmpty()) {

            for (BasketDTO item : basket) {
                Dish dish = dishService.getDishById(item.getDishId())
                                       .orElseThrow(() -> new RuntimeException("Dish not found"));
                dishMap.put(dish.getDishId(), dish); // Add Dish to map
            }
        }
    
        model.addAttribute("basket", basket);
        model.addAttribute("dishes", dishMap);
    
        return "basket";
    }
    

    

    @PostMapping("/updateQuantity")
    public String updateQuantity(@ModelAttribute BasketDTO basketDTO, HttpSession session) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");

        if (basket != null) {
            for (BasketDTO item : basket) {
                if (item.getDishId().equals(basketDTO.getDishId())) {
                    item.setQuantityOrdered(basketDTO.getQuantityOrdered());
                    break;
                }
            }
        }

        return "redirect:/waiter/viewBasket";
    }





    @PostMapping("/removeFromBasket")
    public String removeFromBasket(@RequestParam Long dishId, HttpSession session) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");

        if (basket != null) {
            basket.removeIf(item -> item.getDishId().equals(dishId));
        }

        return "redirect:/waiter/viewBasket";
    }


    @PostMapping("/submitOrder")
    public String submitOrder(@RequestParam("tableId") Long tableId, HttpSession session, Model model) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");
        
        if (basket == null || basket.isEmpty()) {
            model.addAttribute("error", "Basket is empty, no items to order.");
            return "order_list"; 
        }

        // Get the authenticated user's details directly
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Long waiterId = waiterService.findWaiterIdByUsername(username); 
        
        if (waiterId == null) {
            model.addAttribute("error", "Waiter not found for the current user.");
            return "error"; 
        }

        orderService.placeOrder(basket, tableId, waiterId);
        session.removeAttribute("basket");

        return "redirect:/orders";
    }



    @GetMapping("/addToBasketPage")
    public String addToBasketPage(@RequestParam Long dishId, Model model,HttpSession session) {
        List<BasketDTO> basket = (List<BasketDTO>) session.getAttribute("basket");
        if (basket == null) {
            basket = new ArrayList<>();
            session.setAttribute("basket", basket);
        }
        boolean dishInBasket = basket.stream().anyMatch(item -> item.getDishId().equals(dishId));
        if (dishInBasket) {
            // Redirect to "view basket" page if the dish is already in the basket
            return "redirect:/waiter/viewBasket";
        }
        Dish dish = dishService.getDishById(dishId).orElseThrow(() -> new RuntimeException("Dish not found"));
        System.err.println(dish);
        model.addAttribute("dish", dish);
        return "addToBasketForm"; 
    }


}
