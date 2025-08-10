package com.eatery.Cafe.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.eatery.Cafe.Models.Supplier;
import com.eatery.Cafe.Services.SupplierService;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    // List all suppliers
    @GetMapping
    public String listSuppliers(Model model) {
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        model.addAttribute("suppliers", suppliers);
        return "supplier_list"; 
    }

    // Show form to create a new supplier
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "supplier_form";  
    }

    // Show form to edit an existing supplier
    @GetMapping("/{supplierId}")
    public String showEditForm(@PathVariable Long supplierId, Model model) {
        Supplier supplier = supplierService.getSupplierById(supplierId)
            .orElseThrow(() -> new RuntimeException("Supplier not found"));
        model.addAttribute("supplier", supplier);
        return "supplier_form";  
    }

    // Handle form submission (create or update)
    @PostMapping({"/create", "/{supplierId}"})
    public String saveSupplier(@ModelAttribute Supplier supplier) {
        supplierService.saveSupplier(supplier);
        return "redirect:/suppliers";
    }

    // Delete supplier
    @GetMapping("/{supplierId}/delete")
    public String deleteSupplier(@PathVariable Long supplierId) {
        supplierService.deleteSupplier(supplierId);
        return "redirect:/suppliers";
    }
}


