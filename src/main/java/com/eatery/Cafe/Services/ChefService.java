package com.eatery.Cafe.Services;

import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Chef;
import com.eatery.Cafe.Models.Chef_phone;
import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Repositories.ChefRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class ChefService {
    @Autowired
    private ChefRepo chefRepo;

    @Autowired
    private MyUserService myUserService;

    public List<Chef> findAll() {
        return chefRepo.findAll(); // Fetch only working chefs
    }

    public List<Chef> getAllWorkingChefs() {
        return chefRepo.findAllWorkingChefs(); // Fetch only working chefs
    }

    public Optional<Chef> getChefById(Long chefId) {
        return chefRepo.findById(chefId);
    }

    public Long save(Chef chef) {
        return chefRepo.save(chef);
    }

    public void deleteChef(Long chefId) {
        chefRepo.deleteById(chefId);
    }

    public void savePhoneNumber(Long chefId, String phone) {
        Chef_phone chefPhone = new Chef_phone(chefId, phone);
        chefRepo.save_Phone(chefPhone);
    }

    public List<String> getPhonesByChefId(Long chefId) {
         return chefRepo.getPhonesByChefId(chefId);
    }



    // Method to find a Waiter by user ID
    public Optional<Chef> findByUserId(Long userId) {
        return Optional.ofNullable(chefRepo.findByUserId(userId));
    }

    public Long findChefIdByUsername(String username) {
         MyUser myUser = myUserService.findByUsername(username);
         Optional<Chef> ChefOpt = findByUserId(myUser.getId());
         return ChefOpt.map(Chef::getChefId).orElse(null);
    }
    
}
