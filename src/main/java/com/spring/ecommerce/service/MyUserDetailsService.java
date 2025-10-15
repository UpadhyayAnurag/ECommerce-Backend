package com.spring.ecommerce.service;

import com.spring.ecommerce.model.User;
import com.spring.ecommerce.model.UserPrincipal;
import com.spring.ecommerce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

// User Details Service interacts with database and DAO authentication provider to verify user credentials
@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepo.findById(username);
        if(user.isPresent()){
            return new UserPrincipal(user.get());
        }
        else{
            throw new UsernameNotFoundException(username);
        }
    }
}
