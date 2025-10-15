package com.spring.ecommerce.service;

import com.spring.ecommerce.model.User;
import com.spring.ecommerce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

// Service class for managing user operations -> registration, retrieval of user for verification while login
@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public ResponseEntity<Object> addUser(User user) {
        userRepo.save(user);
        if(userRepo.findById(user.getUserId()).isPresent()) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    public List<User> getUsers() {
        return userRepo.findAll();
    }
}
