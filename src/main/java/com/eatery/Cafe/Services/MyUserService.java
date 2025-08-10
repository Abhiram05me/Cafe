package com.eatery.Cafe.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import com.eatery.Cafe.Models.MyUser;
import com.eatery.Cafe.Repositories.MyUserRepo;

@Service
public class MyUserService implements UserDetailsService {
    
    @Autowired
    private MyUserRepo repository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch user from repository by username
        Optional<MyUser> user = repository.findByUsername(username);
        if (user.isPresent()) {
            MyUser userObj = user.get(); // Get the user object from the Optional
            return User.builder()
                    .username(userObj.getUsername()) // Set username
                    .password(userObj.getPassword()) // Set password
                    .roles(getRoles(userObj)) // Set roles
                    .build();
        } else {
            throw new UsernameNotFoundException(username); // Throw exception if user not found
        }
    }

    // Method to extract roles from MyUser entity
    private String[] getRoles(MyUser user) {
        // If roles are not set, return default role "USER"
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            return new String[]{"USER"};
        }
        return user.getRoles().split(","); // Split roles by comma
    }

    // Method to find MyUser by username
    public MyUser findByUsername(String username) {
        Optional<MyUser> user = repository.findByUsername(username);
        if (user.isPresent()) {
            return user.get(); // Return the found user
        } else {
            throw new UsernameNotFoundException("User not found: " + username);
        }
    }

    public Long createChefUser(String username, String password) {
        String encodedPassword = passwordEncoder.encode(password);
        MyUser newUser = new MyUser();
        newUser.setUsername(username);
        newUser.setPassword(encodedPassword);
        newUser.setRoles("CHEF"); // Assign a role as necessary
        return repository.save(newUser); // Save the new user and return the generated user ID
    }
    public Long createOwnerUser(String username, String password) {
        String encodedPassword = passwordEncoder.encode(password);
        MyUser newUser = new MyUser();
        newUser.setUsername(username);
        newUser.setPassword(encodedPassword);
        newUser.setRoles("OWNER"); // Assign the role for the owner
        return repository.save(newUser); // Save the new user and return the generated user ID
    }

    public Long registerUser(MyUser myUser) {
        if (myUser.getPassword() == null || myUser.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }        
        String encodedPassword = passwordEncoder.encode(myUser.getPassword());
        MyUser newUser = new MyUser();
        newUser.setUsername(myUser.getUsername());
        newUser.setPassword(encodedPassword);
        newUser.setRoles("USER");
        return repository.save(newUser);  // Save the user and return the generated userId
    }
}
