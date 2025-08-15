package com.example.BackEndWebApp.service;

import com.example.BackEndWebApp.model.User;
import com.example.BackEndWebApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;
    private UserService service;

    public String register(User user) {
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            return "username already exist";
        }
        userRepository.save(user);
        return "user registred successfully";
    }

    public String login(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password) ? "Login successful" : "Invalid password")
                .orElse("User not found");
    }
}
