package com.eatery.Cafe.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class HomeController{
    
    @GetMapping("/")
    public String home() {
        return "home";
    }
    
    @GetMapping("/home")
    public String handleWelcome() {
      return "home";
    }
  
    @GetMapping("/owner/home")
    public String handleAdminHome() {
      return "home_admin";
    }
  
    @GetMapping("/user/home")
    public String handleUserHome() {
      return "home_user";
    }
    
    @GetMapping("/chef/home")
    public String handleChefHome() {
      return "home_chef";
    }

    @GetMapping("/waiter/home")
    public String handleWiaterHome() {
      return "home_waiter";
    }
  
    @GetMapping("/login")
    public String handleLogin() {
      return "custom_login";
    }

}
