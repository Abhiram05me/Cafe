package com.eatery.Cafe.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.eatery.Cafe.Models.Customer;
import com.eatery.Cafe.Models.MyUser;
// import com.eatery.Cafe.Models.Supplier;
import com.eatery.Cafe.Services.CustomerService;
import com.eatery.Cafe.Services.MyUserService;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private MyUserService myUserService;

    @Autowired
    private CustomerService customerService;

    // Step 1: Register the MyUser and get the generated userId
    @PostMapping("/user")
    public String registerUser(@ModelAttribute MyUser myUser, RedirectAttributes redirectAttributes) {
        // myUser.setRoles("User");  // Set roles for the MyUser instance
        Long userId = myUserService.registerUser(myUser);  // Save user and retrieve generated userId
        return "redirect:/register/customer/" + userId;   // Redirect with userId as a path variable
    }


    @GetMapping
    public String registerUser(Model model) {
        model.addAttribute("user", new MyUser());
        return "user_registration";  // This will render supplier_form.html
    }

    // Step 2: Show customer registration form with the userId populated
    @GetMapping("/customer/{userId}")
    public String showCustomerRegistrationForm(@PathVariable("userId") Long userId, Model model) {
        Customer customer = new Customer();
        customer.setUserId(userId);  // Set the userId into the customer object
        model.addAttribute("customer", customer);
        return "customer_registration";  // Render the customer registration form
    }

    // Step 3: Save the customer details, ensuring the userId is included
    @PostMapping("/customer")
    public String registerCustomer(@ModelAttribute Customer customer) {
        // System.out.println(customer);
        customerService.registerCustomer(customer);  // Save customer with userId linked
        return "redirect:/login";  // Redirect to login after successful registration
    }
}

