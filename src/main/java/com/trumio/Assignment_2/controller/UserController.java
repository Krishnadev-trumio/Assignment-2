package com.trumio.Assignment_2.controller;


import com.trumio.Assignment_2.Utils.CustomUserDetails;
import com.trumio.Assignment_2.model.User;
import com.trumio.Assignment_2.repository.UserRepo;
import com.trumio.Assignment_2.service.CustomeUserDetailService;
import com.trumio.Assignment_2.service.JWTService;
import com.trumio.Assignment_2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserRepo userRepo;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomeUserDetailService customeUserDetailService;
    private final JWTService jwtService;
    public UserController(UserRepo userRepo,
                          PasswordEncoder passwordEncoder ,
                          AuthenticationManager authenticationManager ,
                          CustomeUserDetailService customeUserDetailService,
                          JWTService jwtService,
                          UserService userService ) {
        this.userRepo = userRepo;
        this.passwordEncoder=passwordEncoder;
        this.authenticationManager=authenticationManager;
        this.customeUserDetailService=customeUserDetailService;
        this.jwtService=jwtService;
        this.userService=userService;
    }



    @PostMapping("/register")
    public ResponseEntity<Map<String,String>> register(@RequestBody User user){
        Map<String, String> map = new HashMap<>();
        User existingUser = userRepo.findByUsername(user.getUsername());
        if (existingUser!=null){
            map.put("Error","UserName already Exists");
            return ResponseEntity.status(400).body(map);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);

        map.put("status","created user");
        return ResponseEntity.status(200).body(map);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody User user){
        Map<String ,String> h = new HashMap<>();
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername() , user.getPassword()));
        UserDetails userDetails = customeUserDetailService.loadUserByUsername(user.getUsername());
        String token=jwtService.generateToken(userDetails);
        h.put("Status","Successful Login");
        h.put("token",token);
        return ResponseEntity.status(200).body(h);
    }





}
