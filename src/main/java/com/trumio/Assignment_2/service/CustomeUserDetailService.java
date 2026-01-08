package com.trumio.Assignment_2.service;


import com.trumio.Assignment_2.Utils.CustomUserDetails;
import com.trumio.Assignment_2.model.User;
import com.trumio.Assignment_2.repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomeUserDetailService implements UserDetailsService {
    private UserRepo userRepo;

    public CustomeUserDetailService(UserRepo userRepo){
        this.userRepo= userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username);
//        User user = userRepo.findByName(username);
        return new CustomUserDetails(user);
    }
}
