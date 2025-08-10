package com.eatery.Cafe.Services;

import java.util.Optional;
import java.util.Set;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Dish;
import com.eatery.Cafe.Repositories.DishRepo;
import com.eatery.Cafe.Repositories.OrderRepo;

@Service
public class DishService {
    
    @Autowired
    private DishRepo dishRepo;
    @Autowired
    private OrderRepo orderRepo;

    // Get a dish by its ID
    public Optional<Dish> getDishById(Long id) {
        return dishRepo.findById(id);
    }

    // Get all dishes
    public List<Dish> getAllDishes() {
        return dishRepo.findAll(); // Assuming findAll() method is implemented
    } 

    // Create a new dish
    public void createDish(Dish dish) {
        try {
            dishRepo.save(dish);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create dish", e);
        }
    }

    // Update an existing dish
    public void updateDish(Long id, Dish updatedDish) {
        Optional<Dish> existingDish = dishRepo.findById(id);
        if (existingDish.isPresent()) {
            Dish dish = existingDish.get();
            dish.setName(updatedDish.getName());
            dish.setType(updatedDish.getType());
            dish.setPrice(updatedDish.getPrice());
            dish.setCategory(updatedDish.getCategory());

            try {
                dishRepo.update(dish); // Use save() for update as well
            } catch (Exception e) {
                throw new RuntimeException("Failed to update dish with id: " + id, e);
            }
        } else {
            throw new NoSuchElementException("Dish not found with id: " + id);
        }
    }

    // Delete a dish by its ID
    public void deleteDish(Long id) {
        try {
            dishRepo.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete dish with id: " + id, e);
        }
    }

    // Get dishes by category
    public List<Dish> getDishesByCategory(String category) {
        try {
            return dishRepo.findByCategory(category);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching dishes by category", e);
        }
    }

    // Get dishes by name
    public List<Dish> getDishesByName(String name) {
        try {
            return dishRepo.findByName(name);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching dishes by name", e);
        }
    }

    public List<Dish> getAllDishesByIds(Set<Long> dishIds) {
        return orderRepo.findAllByIds(dishIds);
    }

}
