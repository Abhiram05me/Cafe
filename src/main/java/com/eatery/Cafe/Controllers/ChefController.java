package com.eatery.Cafe.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.eatery.Cafe.Models.Chef;
import com.eatery.Cafe.Services.ChefService;
import com.eatery.Cafe.Services.MyUserService;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@Controller
@RequestMapping("/chefs")
public class ChefController {
    @Autowired
    private ChefService chefService;

    @Autowired
    private MyUserService MyUserService; // Service to handle user operations

    @GetMapping
    public String listChefs(Model model) {
        List<Chef> chefs = chefService.getAllWorkingChefs();
        model.addAttribute("chefs", chefs);
        return "chef_list"; 
    }

    @GetMapping("/all")
    public String listall(Model model) {
        List<Chef> chefs = chefService.findAll();
        model.addAttribute("chefs", chefs);
        return "chef_list"; 
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("chef", new Chef());
        return "chef_form"; 
    }

    @GetMapping("/{chefId}")
    public String showEditForm(@PathVariable Long chefId, Model model) {
        Chef chef = chefService.getChefById(chefId)
            .orElseThrow(() -> new RuntimeException("Chef not found"));
        List<String> phoneNumbers = chefService.getPhonesByChefId(chefId);    
        chef.setPhoneNo1(phoneNumbers.get(0));
        chef.setPhoneNo2(phoneNumbers.get(1));
        model.addAttribute("chef", chef);
        return "chef_form"; 
    }
    @PreAuthorize("hasAnyRole('OWNER')")
    @PostMapping({"/create"})
    public String saveChef(@ModelAttribute Chef chef,
                           @RequestParam String username,
                           @RequestParam String password) {
        // // Validate password
        // if (!password.equals(confirmPassword)) {
        //     throw new RuntimeException("Passwords do not match");
        // }

        // Create the user and get the user ID
        Long userId = MyUserService.createChefUser(username, password); // Create the user first

        // Set userId in the chef and save
        chef.setUserId(userId);
        Long chefId=chefService.save(chef);
        chefService.savePhoneNumber(chefId,chef.getPhoneNo1());
        chefService.savePhoneNumber(chefId,chef.getPhoneNo2());
        
        return "redirect:/chefs";
    }
    
    @PostMapping({"/{chefId}"})
    public String saveChef(@ModelAttribute Chef chef) {
        chefService.save(chef);
        return "redirect:/chefs/all";
    }

    @GetMapping("/{chefId}/delete")
    public String deleteChef(@PathVariable Long chefId) {
        chefService.deleteChef(chefId);
        return "redirect:/chefs";
    }

    
}
