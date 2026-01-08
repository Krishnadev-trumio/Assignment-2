package com.trumio.Assignment_2.service;

import com.trumio.Assignment_2.Utils.CustomUserDetails;
import com.trumio.Assignment_2.model.User;
import com.trumio.Assignment_2.repository.UserRepo;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User saveUser(User user){
        return userRepo.save(user);
    }

    public User getAdmin(Authentication authentication){
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userRepo.findByUsername(userDetails.getUsername());
    }
}
