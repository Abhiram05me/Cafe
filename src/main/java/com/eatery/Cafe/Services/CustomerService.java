package com.eatery.Cafe.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Customer;
// import com.eatery.Cafe.Repositories.ChefRepo;
import com.eatery.Cafe.Repositories.CustomerRepo;

@Service
public class CustomerService {

      @Autowired
      CustomerRepo CustomerRepo;
      
       public void registerCustomer(Customer customer) {
        CustomerRepo.save(customer);  // Save the customer details, including the linked userId
    }
}
