package com.eatery.Cafe.Services;

import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Models.Owner;
import com.eatery.Cafe.Models.OwnerPhone;
// import com.eatery.Cafe.Models.Waiter;
import com.eatery.Cafe.Repositories.OwnerRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepo ownerRepo;

    @Autowired
    private MyUserService myUserService;

    public List<Owner> getAllOwners() {
        return ownerRepo.findAll();
    }

    public Optional<Owner> getOwnerById(Long ownerId) {
        return ownerRepo.findById(ownerId);
    }

    public Long save(Owner owner) {
        return ownerRepo.save(owner);
    }

    public void deleteOwner(Long ownerId) {
        ownerRepo.deleteById(ownerId);
    }

    public void savePhoneNumber(Long ownerId, String phone) {
        OwnerPhone ownerPhone = new OwnerPhone(ownerId, phone);
        ownerRepo.savePhone(ownerPhone);
    }

    public List<String> getPhonesByOwnerId(Long ownerId) {
        return ownerRepo.getPhonesByOwnerId(ownerId);
    }

    // Method to find a Waiter by user ID
    public Optional<Owner> findByUserId(Long userId) {
        return Optional.ofNullable(ownerRepo.findByUserId(userId));
    }

    public Long findOwnerIdByUsername(String username) {
        MyUser myUser = myUserService.findByUsername(username);
        Optional<Owner> ownerOpt = findByUserId(myUser.getId());
        return ownerOpt.map(Owner::getOwnerId).orElse(null);
    }
}
