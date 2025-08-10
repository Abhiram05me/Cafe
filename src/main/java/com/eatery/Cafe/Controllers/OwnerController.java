package com.eatery.Cafe.Controllers;

import com.eatery.Cafe.Models.Owner;
import com.eatery.Cafe.Services.OwnerService;
import com.eatery.Cafe.Services.MyUserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private MyUserService myUserService;

    @GetMapping
    public String listOwners(Model model) {
        List<Owner> owners = ownerService.getAllOwners();
        model.addAttribute("owners", owners);
        return "owner_list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("owner", new Owner());
        return "owner_form";
    }

    @GetMapping("/{ownerId}")
    public String showEditForm(@PathVariable Long ownerId, Model model) {
        Owner owner = ownerService.getOwnerById(ownerId)
            .orElseThrow(() -> new RuntimeException("Owner not found"));
        List<String> phoneNumbers = ownerService.getPhonesByOwnerId(ownerId);
        owner.setPhoneNo1(phoneNumbers.get(0));
        owner.setPhoneNo2(phoneNumbers.get(1));
        model.addAttribute("owner", owner);
        return "owner_form";
    }

    @PostMapping("/create")
    public String saveOwner(@ModelAttribute Owner owner,
                            @RequestParam String username,
                            @RequestParam String password) {
        Long userId = myUserService.createOwnerUser(username, password);
        owner.setUserId(userId);
        Long ownerId = ownerService.save(owner);
        ownerService.savePhoneNumber(ownerId, owner.getPhoneNo1());
        ownerService.savePhoneNumber(ownerId, owner.getPhoneNo2());
        return "redirect:/owners";
    }

    @PostMapping("/{ownerId}")
    public String updateOwner(@ModelAttribute Owner owner) {
        ownerService.save(owner);
        return "redirect:/owners";
    }

    @GetMapping("/{ownerId}/delete")
    public String deleteOwner(@PathVariable Long ownerId) {
        ownerService.deleteOwner(ownerId);
        return "redirect:/owners";
    }
}
