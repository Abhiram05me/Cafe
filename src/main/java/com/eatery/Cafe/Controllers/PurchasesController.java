package com.eatery.Cafe.Controllers;

import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Models.Purchases;
import com.eatery.Cafe.Services.InventoryService;
import com.eatery.Cafe.Services.MyUserService;
import com.eatery.Cafe.Services.OwnerService;
import com.eatery.Cafe.Services.PurchasesService;
import com.eatery.Cafe.Services.SupplierService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/purchases")
public class PurchasesController {

    @Autowired
    private PurchasesService purchasesService;

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private MyUserService myUserService;

    @Autowired
    private OwnerService ownerService;

    // Endpoint to get all purchases
    @GetMapping("/all")
    public String getAllPurchases(Model model) {
        List<Purchases> purchasesList = purchasesService.getAllPurchases();
        model.addAttribute("purchasesList", purchasesList);
        return "Purchases_list";
    }

    // Endpoint to display the form
    @GetMapping("/form")
    public String showCreatePurchaseForm(Model model) {
        model.addAttribute("purchase", new Purchases());
        model.addAttribute("inventories", inventoryService.getAllInventories());
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "Purchases_form";
    }

    // Endpoint to handle form submission
    @PostMapping("/save")
    public String createPurchase(@ModelAttribute Purchases purchase,Model model) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
    
        MyUser myUser = myUserService.findByUsername(username);
        if (myUser == null) {
            model.addAttribute("error", "User not found.");
            return "order_list";
        }
        
            // Check if the user is a waiter and fetch their orders if true
        Long ownerId = ownerService.findOwnerIdByUsername(username);
        purchase.setSanctionedBy(ownerId);
        System.err.println(ownerId);
        purchasesService.savePurchase(purchase);
        return "redirect:/all";
    }
}



// String username = SecurityContextHolder.getContext().getAuthentication().getName();
    
//             MyUser myUser = myUserService.findByUsername(username);
//             if (myUser == null) {
//                 model.addAttribute("error", "User not found.");
//                 return "order_list";
//             }
    
//             // Check if the user is a waiter and fetch their orders if true
//             Long waiterId = waiterService.findWaiterIdByUsername(username)