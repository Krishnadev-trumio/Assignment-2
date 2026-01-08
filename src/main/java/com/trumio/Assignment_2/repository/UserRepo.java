package com.trumio.Assignment_2.repository;

import com.trumio.Assignment_2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
    User findByUsername(String username);
//    User findByName(String username);
}
