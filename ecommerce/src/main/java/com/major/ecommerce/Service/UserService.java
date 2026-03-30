package com.major.ecommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.major.ecommerce.Model.User;
import com.major.ecommerce.Repo.UserRepository;

@Service
public class UserService {

     @Autowired
     UserRepository userRepository;

     @Autowired
     PasswordEncoder passwordEncoder;

     public void saveUser(User user){
        
        // encode password before saving
        user.setRole("ROLE_USER");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
         
     }
}

