package com.eatery.Cafe.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Models.Waiter;
import com.eatery.Cafe.Repositories.WaiterRepo;

@Service
public class WaiterService {
    
    @Autowired
    private WaiterRepo waiterRepo;
    @Autowired
    private MyUserService myUserService;

    // Method to find a Waiter by user ID
    public Optional<Waiter> findByUserId(Long userId) {
        return Optional.ofNullable(waiterRepo.findByUserId(userId));
    }

    public Long findWaiterIdByUsername(String username) {
         MyUser myUser = myUserService.findByUsername(username);
         Optional<Waiter> waiterOpt = findByUserId(myUser.getId());
         return waiterOpt.map(Waiter::getWaiterId).orElse(null);
    }

    
    // Other existing methods...
}
